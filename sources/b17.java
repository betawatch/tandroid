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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b17 extends df9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public z07 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ d17 x;

    public b17(d17 d17Var) {
        this.x = d17Var;
        Context context = d17Var.E;
        this.d = LayoutInflater.from(context);
        this.e = p2f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = p2f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = p2f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = p2f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        this.x.M.values().remove(zf9Var);
    }

    public final void D(int i, View view) {
        b07 b07Var = new b07(i, view.getLayoutParams().height, view, (byte) 1);
        b07Var.setAnimationListener(new ge(this, (byte) 2));
        b07Var.setDuration(this.s);
        b07Var.setInterpolator(this.w);
        view.startAnimation(b07Var);
    }

    public final Drawable E(p17 p17Var) {
        Uri uri = p17Var.f;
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
        int i = p17Var.n;
        return i != 1 ? i != 2 ? p17Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        f17 f17Var;
        d17 d17Var = this.x;
        ArrayList arrayList = d17Var.y;
        arrayList.clear();
        ArrayList arrayList2 = d17Var.w;
        ArrayList arrayList3 = new ArrayList();
        o17 o17Var = d17Var.r.a;
        r17.b();
        for (p17 p17Var : DesugarCollections.unmodifiableList(o17Var.b)) {
            w64 b = d17Var.r.b(p17Var);
            if (b != null && (f17Var = (f17) b.b) != null && f17Var.d) {
                arrayList3.add(p17Var);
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
        d17 d17Var = this.x;
        ArrayList arrayList2 = d17Var.x;
        Context context = d17Var.E;
        ArrayList arrayList3 = d17Var.w;
        this.r = new z07(d17Var.r, 1);
        ArrayList arrayList4 = d17Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new z07(d17Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new z07((p17) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                p17 p17Var = (p17) obj2;
                if (!arrayList4.contains(p17Var)) {
                    if (!z2) {
                        d17Var.r.getClass();
                        g17 a = p17.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new z07(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new z07(p17Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                p17 p17Var2 = (p17) obj3;
                p17 p17Var3 = d17Var.r;
                if (p17Var3 != p17Var2) {
                    if (!z) {
                        p17Var3.getClass();
                        g17 a2 = p17.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new z07(k, 2));
                        z = true;
                    }
                    arrayList.add(new z07(p17Var2, 4));
                }
            }
        }
        F();
    }

    @Override // df9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // df9
    public final int d(int i) {
        z07 z07Var;
        if (i == 0) {
            z07Var = this.r;
        } else {
            z07Var = (z07) this.c.get(i - 1);
        }
        return z07Var.b;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        w64 b;
        f17 f17Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (z07) arrayList.get(i - 1)).b;
        boolean z = true;
        z07 z07Var = i == 0 ? this.r : (z07) arrayList.get(i - 1);
        d17 d17Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            d17Var.M.put(((p17) z07Var.a).c, (v07) zf9Var);
            x07 x07Var = (x07) zf9Var;
            View view = x07Var.a;
            d17 d17Var2 = x07Var.B.x;
            if (d17Var2.j0 && DesugarCollections.unmodifiableList(d17Var2.r.v).size() > 1) {
                i2 = x07Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            p17 p17Var = (p17) z07Var.a;
            x07Var.t(p17Var);
            x07Var.z.setText(p17Var.d);
            return;
        }
        if (b2 == 2) {
            ((y07) zf9Var).v.setText(z07Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                xpb.b();
                return;
            }
            w07 w07Var = (w07) zf9Var;
            View view2 = w07Var.v;
            p17 p17Var2 = (p17) z07Var.a;
            w07Var.A = p17Var2;
            ImageView imageView = w07Var.w;
            imageView.setVisibility(0);
            w07Var.x.setVisibility(4);
            b17 b17Var = w07Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(b17Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == p17Var2) ? w07Var.z : 1.0f);
            view2.setOnClickListener(new h6(w07Var, (byte) 11));
            imageView.setImageDrawable(b17Var.E(p17Var2));
            w07Var.y.setText(p17Var2.d);
            return;
        }
        d17Var.M.put(((p17) z07Var.a).c, (v07) zf9Var);
        a17 a17Var = (a17) zf9Var;
        float f = a17Var.F;
        h6 h6Var = a17Var.H;
        ImageView imageView2 = a17Var.A;
        View view3 = a17Var.z;
        CheckBox checkBox = a17Var.E;
        p17 p17Var3 = (p17) z07Var.a;
        b17 b17Var2 = a17Var.I;
        d17 d17Var3 = b17Var2.x;
        if (p17Var3 == d17Var3.r && DesugarCollections.unmodifiableList(p17Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(p17Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p17 p17Var4 = (p17) it.next();
                if (!d17Var3.w.contains(p17Var4)) {
                    p17Var3 = p17Var4;
                    break;
                }
            }
        }
        a17Var.t(p17Var3);
        imageView2.setImageDrawable(b17Var2.E(p17Var3));
        a17Var.C.setText(p17Var3.d);
        checkBox.setVisibility(0);
        boolean v = a17Var.v(p17Var3);
        boolean z2 = !d17Var3.y.contains(p17Var3) && (!a17Var.v(p17Var3) || DesugarCollections.unmodifiableList(d17Var3.r.v).size() >= 2) && (!a17Var.v(p17Var3) || ((b = d17Var3.r.b(p17Var3)) != null && ((f17Var = (f17) b.b) == null || f17Var.c)));
        checkBox.setChecked(v);
        a17Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        a17Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = a17Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = a17Var.D;
        if (v && !a17Var.v.e()) {
            i2 = a17Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new x07(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new y07(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new a17(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new w07(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        xpb.b();
        return null;
    }
}
