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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j87 extends un9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public h87 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ l87 x;

    public j87(l87 l87Var) {
        this.x = l87Var;
        Context context = l87Var.H;
        this.d = LayoutInflater.from(context);
        this.e = wzg.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = wzg.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = wzg.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = wzg.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        this.x.P.values().remove(qo9Var);
    }

    public final void D(int i, View view) {
        j77 j77Var = new j77(i, view.getLayoutParams().height, view, (byte) 1);
        j77Var.setAnimationListener(new hf(this, (byte) 2));
        j77Var.setDuration(this.s);
        j77Var.setInterpolator(this.w);
        view.startAnimation(j77Var);
    }

    public final Drawable E(x87 x87Var) {
        Uri uri = x87Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.H.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = x87Var.n;
        return i != 1 ? i != 2 ? x87Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        n87 n87Var;
        l87 l87Var = this.x;
        ArrayList arrayList = l87Var.y;
        arrayList.clear();
        ArrayList arrayList2 = l87Var.w;
        ArrayList arrayList3 = new ArrayList();
        w87 w87Var = l87Var.r.a;
        z87.b();
        for (x87 x87Var : DesugarCollections.unmodifiableList(w87Var.b)) {
            al3 b = l87Var.r.b(x87Var);
            if (b != null && (n87Var = (n87) b.b) != null && n87Var.d) {
                arrayList3.add(x87Var);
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
        l87 l87Var = this.x;
        ArrayList arrayList2 = l87Var.x;
        Context context = l87Var.H;
        ArrayList arrayList3 = l87Var.w;
        this.r = new h87(l87Var.r, 1);
        ArrayList arrayList4 = l87Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new h87(l87Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new h87((x87) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                x87 x87Var = (x87) obj2;
                if (!arrayList4.contains(x87Var)) {
                    if (!z2) {
                        l87Var.r.getClass();
                        o87 a = x87.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new h87(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new h87(x87Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                x87 x87Var2 = (x87) obj3;
                x87 x87Var3 = l87Var.r;
                if (x87Var3 != x87Var2) {
                    if (!z) {
                        x87Var3.getClass();
                        o87 a2 = x87.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new h87(k, 2));
                        z = true;
                    }
                    arrayList.add(new h87(x87Var2, 4));
                }
            }
        }
        F();
    }

    @Override // un9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // un9
    public final int d(int i) {
        h87 h87Var;
        if (i == 0) {
            h87Var = this.r;
        } else {
            h87Var = (h87) this.c.get(i - 1);
        }
        return h87Var.b;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        al3 b;
        n87 n87Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (h87) arrayList.get(i - 1)).b;
        boolean z = true;
        h87 h87Var = i == 0 ? this.r : (h87) arrayList.get(i - 1);
        l87 l87Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            l87Var.P.put(((x87) h87Var.a).c, (d87) qo9Var);
            f87 f87Var = (f87) qo9Var;
            View view = f87Var.a;
            l87 l87Var2 = f87Var.B.x;
            if (l87Var2.m0 && DesugarCollections.unmodifiableList(l87Var2.r.v).size() > 1) {
                i2 = f87Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            x87 x87Var = (x87) h87Var.a;
            f87Var.t(x87Var);
            f87Var.z.setText(x87Var.d);
            return;
        }
        if (b2 == 2) {
            ((g87) qo9Var).v.setText(h87Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                ujd.a();
                return;
            }
            e87 e87Var = (e87) qo9Var;
            View view2 = e87Var.v;
            x87 x87Var2 = (x87) h87Var.a;
            e87Var.A = x87Var2;
            ImageView imageView = e87Var.w;
            imageView.setVisibility(0);
            e87Var.x.setVisibility(4);
            j87 j87Var = e87Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(j87Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == x87Var2) ? e87Var.z : 1.0f);
            view2.setOnClickListener(new h6(e87Var, (byte) 11));
            imageView.setImageDrawable(j87Var.E(x87Var2));
            e87Var.y.setText(x87Var2.d);
            return;
        }
        l87Var.P.put(((x87) h87Var.a).c, (d87) qo9Var);
        i87 i87Var = (i87) qo9Var;
        float f = i87Var.F;
        h6 h6Var = i87Var.H;
        ImageView imageView2 = i87Var.A;
        View view3 = i87Var.z;
        CheckBox checkBox = i87Var.E;
        x87 x87Var3 = (x87) h87Var.a;
        j87 j87Var2 = i87Var.I;
        l87 l87Var3 = j87Var2.x;
        if (x87Var3 == l87Var3.r && DesugarCollections.unmodifiableList(x87Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(x87Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                x87 x87Var4 = (x87) it.next();
                if (!l87Var3.w.contains(x87Var4)) {
                    x87Var3 = x87Var4;
                    break;
                }
            }
        }
        i87Var.t(x87Var3);
        imageView2.setImageDrawable(j87Var2.E(x87Var3));
        i87Var.C.setText(x87Var3.d);
        checkBox.setVisibility(0);
        boolean v = i87Var.v(x87Var3);
        boolean z2 = !l87Var3.y.contains(x87Var3) && (!i87Var.v(x87Var3) || DesugarCollections.unmodifiableList(l87Var3.r.v).size() >= 2) && (!i87Var.v(x87Var3) || ((b = l87Var3.r.b(x87Var3)) != null && ((n87Var = (n87) b.b) == null || n87Var.c)));
        checkBox.setChecked(v);
        i87Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        i87Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = i87Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = i87Var.D;
        if (v && !i87Var.v.e()) {
            i2 = i87Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new f87(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new g87(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new i87(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new e87(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        ujd.a();
        return null;
    }
}
