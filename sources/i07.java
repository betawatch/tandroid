// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class i07 extends ie9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public g07 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ k07 x;

    public i07(k07 k07Var) {
        this.x = k07Var;
        Context context = k07Var.E;
        this.d = LayoutInflater.from(context);
        this.e = d2f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = d2f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = d2f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = d2f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // ie9
    public final void A(ef9 ef9Var) {
        this.x.M.values().remove(ef9Var);
    }

    public final void D(int i, View view) {
        iz6 iz6Var = new iz6(i, view.getLayoutParams().height, view, (byte) 1);
        iz6Var.setAnimationListener(new ae(this, (byte) 2));
        iz6Var.setDuration(this.s);
        iz6Var.setInterpolator(this.w);
        view.startAnimation(iz6Var);
    }

    public final Drawable E(x07 x07Var) {
        Uri uri = x07Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.E.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = x07Var.n;
        return i != 1 ? i != 2 ? x07Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        m07 m07Var;
        k07 k07Var = this.x;
        ArrayList arrayList = k07Var.y;
        arrayList.clear();
        ArrayList arrayList2 = k07Var.w;
        ArrayList arrayList3 = new ArrayList();
        w07 w07Var = k07Var.r.a;
        z07.b();
        for (x07 x07Var : DesugarCollections.unmodifiableList(w07Var.b)) {
            ad3 b = k07Var.r.b(x07Var);
            if (b != null && (m07Var = (m07) b.b) != null && m07Var.d) {
                arrayList3.add(x07Var);
            }
        }
        HashSet hashSet = new HashSet(arrayList2);
        hashSet.removeAll(arrayList3);
        arrayList.addAll(hashSet);
        f();
    }

    public final void G() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        k07 k07Var = this.x;
        ArrayList arrayList2 = k07Var.x;
        Context context = k07Var.E;
        ArrayList arrayList3 = k07Var.w;
        this.r = new g07(k07Var.r, 1);
        ArrayList arrayList4 = k07Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new g07(k07Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new g07((x07) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                x07 x07Var = (x07) obj2;
                if (!arrayList4.contains(x07Var)) {
                    if (!z2) {
                        k07Var.r.getClass();
                        n07 a = x07.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new g07(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new g07(x07Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                x07 x07Var2 = (x07) obj3;
                x07 x07Var3 = k07Var.r;
                if (x07Var3 != x07Var2) {
                    if (!z) {
                        x07Var3.getClass();
                        n07 a2 = x07.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new g07(k, 2));
                        z = true;
                    }
                    arrayList.add(new g07(x07Var2, 4));
                }
            }
        }
        F();
    }

    @Override // ie9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // ie9
    public final int d(int i) {
        g07 g07Var;
        if (i == 0) {
            g07Var = this.r;
        } else {
            g07Var = (g07) this.c.get(i - 1);
        }
        return g07Var.b;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        ad3 b;
        m07 m07Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (g07) arrayList.get(i - 1)).b;
        boolean z = true;
        g07 g07Var = i == 0 ? this.r : (g07) arrayList.get(i - 1);
        k07 k07Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            k07Var.M.put(((x07) g07Var.a).c, (c07) ef9Var);
            e07 e07Var = (e07) ef9Var;
            View view = e07Var.a;
            k07 k07Var2 = e07Var.B.x;
            if (k07Var2.j0 && DesugarCollections.unmodifiableList(k07Var2.r.v).size() > 1) {
                i2 = e07Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            x07 x07Var = (x07) g07Var.a;
            e07Var.t(x07Var);
            e07Var.z.setText(x07Var.d);
            return;
        }
        if (b2 == 2) {
            ((f07) ef9Var).v.setText(g07Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                fpb.b();
                return;
            }
            d07 d07Var = (d07) ef9Var;
            View view2 = d07Var.v;
            x07 x07Var2 = (x07) g07Var.a;
            d07Var.A = x07Var2;
            ImageView imageView = d07Var.w;
            imageView.setVisibility(0);
            d07Var.x.setVisibility(4);
            i07 i07Var = d07Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(i07Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == x07Var2) ? d07Var.z : 1.0f);
            view2.setOnClickListener(new h6(d07Var, (byte) 11));
            imageView.setImageDrawable(i07Var.E(x07Var2));
            d07Var.y.setText(x07Var2.d);
            return;
        }
        k07Var.M.put(((x07) g07Var.a).c, (c07) ef9Var);
        h07 h07Var = (h07) ef9Var;
        float f = h07Var.F;
        h6 h6Var = h07Var.H;
        ImageView imageView2 = h07Var.A;
        View view3 = h07Var.z;
        CheckBox checkBox = h07Var.E;
        x07 x07Var3 = (x07) g07Var.a;
        i07 i07Var2 = h07Var.I;
        k07 k07Var3 = i07Var2.x;
        if (x07Var3 == k07Var3.r && DesugarCollections.unmodifiableList(x07Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(x07Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                x07 x07Var4 = (x07) it.next();
                if (!k07Var3.w.contains(x07Var4)) {
                    x07Var3 = x07Var4;
                    break;
                }
            }
        }
        h07Var.t(x07Var3);
        imageView2.setImageDrawable(i07Var2.E(x07Var3));
        h07Var.C.setText(x07Var3.d);
        checkBox.setVisibility(0);
        boolean v = h07Var.v(x07Var3);
        boolean z2 = !k07Var3.y.contains(x07Var3) && (!h07Var.v(x07Var3) || DesugarCollections.unmodifiableList(k07Var3.r.v).size() >= 2) && (!h07Var.v(x07Var3) || ((b = k07Var3.r.b(x07Var3)) != null && ((m07Var = (m07) b.b) == null || m07Var.c)));
        checkBox.setChecked(v);
        h07Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        h07Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = h07Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = h07Var.D;
        if (v && !h07Var.v.e()) {
            i2 = h07Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new e07(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new f07(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new h07(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new d07(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        fpb.b();
        return null;
    }
}
