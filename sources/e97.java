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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class e97 extends zo9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public c97 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ g97 x;

    public e97(g97 g97Var) {
        this.x = g97Var;
        Context context = g97Var.H;
        this.d = LayoutInflater.from(context);
        this.e = aif.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = aif.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = aif.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = aif.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        this.x.P.values().remove(vp9Var);
    }

    public final void D(int i, View view) {
        e87 e87Var = new e87(i, view.getLayoutParams().height, view, (byte) 1);
        e87Var.setAnimationListener(new jf(this, (byte) 2));
        e87Var.setDuration(this.s);
        e87Var.setInterpolator(this.w);
        view.startAnimation(e87Var);
    }

    public final Drawable E(t97 t97Var) {
        Uri uri = t97Var.f;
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
        int i = t97Var.n;
        return i != 1 ? i != 2 ? t97Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        i97 i97Var;
        g97 g97Var = this.x;
        ArrayList arrayList = g97Var.y;
        arrayList.clear();
        ArrayList arrayList2 = g97Var.w;
        ArrayList arrayList3 = new ArrayList();
        s97 s97Var = g97Var.r.a;
        v97.b();
        for (t97 t97Var : DesugarCollections.unmodifiableList(s97Var.b)) {
            ei3 b = g97Var.r.b(t97Var);
            if (b != null && (i97Var = (i97) b.a) != null && i97Var.d) {
                arrayList3.add(t97Var);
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
        g97 g97Var = this.x;
        ArrayList arrayList2 = g97Var.x;
        Context context = g97Var.H;
        ArrayList arrayList3 = g97Var.w;
        this.r = new c97(g97Var.r, 1);
        ArrayList arrayList4 = g97Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new c97(g97Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new c97((t97) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                t97 t97Var = (t97) obj2;
                if (!arrayList4.contains(t97Var)) {
                    if (!z2) {
                        g97Var.r.getClass();
                        j97 a = t97.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new c97(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new c97(t97Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                t97 t97Var2 = (t97) obj3;
                t97 t97Var3 = g97Var.r;
                if (t97Var3 != t97Var2) {
                    if (!z) {
                        t97Var3.getClass();
                        j97 a2 = t97.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new c97(k, 2));
                        z = true;
                    }
                    arrayList.add(new c97(t97Var2, 4));
                }
            }
        }
        F();
    }

    @Override // zo9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // zo9
    public final int d(int i) {
        c97 c97Var;
        if (i == 0) {
            c97Var = this.r;
        } else {
            c97Var = (c97) this.c.get(i - 1);
        }
        return c97Var.b;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        ei3 b;
        i97 i97Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (c97) arrayList.get(i - 1)).b;
        boolean z = true;
        c97 c97Var = i == 0 ? this.r : (c97) arrayList.get(i - 1);
        g97 g97Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            g97Var.P.put(((t97) c97Var.a).c, (y87) vp9Var);
            a97 a97Var = (a97) vp9Var;
            View view = a97Var.a;
            g97 g97Var2 = a97Var.B.x;
            if (g97Var2.m0 && DesugarCollections.unmodifiableList(g97Var2.r.v).size() > 1) {
                i2 = a97Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            t97 t97Var = (t97) c97Var.a;
            a97Var.t(t97Var);
            a97Var.z.setText(t97Var.d);
            return;
        }
        if (b2 == 2) {
            ((b97) vp9Var).v.setText(c97Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                w5c.e();
                return;
            }
            z87 z87Var = (z87) vp9Var;
            View view2 = z87Var.v;
            t97 t97Var2 = (t97) c97Var.a;
            z87Var.A = t97Var2;
            ImageView imageView = z87Var.w;
            imageView.setVisibility(0);
            z87Var.x.setVisibility(4);
            e97 e97Var = z87Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(e97Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == t97Var2) ? z87Var.z : 1.0f);
            view2.setOnClickListener(new h6(z87Var, (byte) 11));
            imageView.setImageDrawable(e97Var.E(t97Var2));
            z87Var.y.setText(t97Var2.d);
            return;
        }
        g97Var.P.put(((t97) c97Var.a).c, (y87) vp9Var);
        d97 d97Var = (d97) vp9Var;
        float f = d97Var.F;
        h6 h6Var = d97Var.H;
        ImageView imageView2 = d97Var.A;
        View view3 = d97Var.z;
        CheckBox checkBox = d97Var.E;
        t97 t97Var3 = (t97) c97Var.a;
        e97 e97Var2 = d97Var.I;
        g97 g97Var3 = e97Var2.x;
        if (t97Var3 == g97Var3.r && DesugarCollections.unmodifiableList(t97Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(t97Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                t97 t97Var4 = (t97) it.next();
                if (!g97Var3.w.contains(t97Var4)) {
                    t97Var3 = t97Var4;
                    break;
                }
            }
        }
        d97Var.t(t97Var3);
        imageView2.setImageDrawable(e97Var2.E(t97Var3));
        d97Var.C.setText(t97Var3.d);
        checkBox.setVisibility(0);
        boolean v = d97Var.v(t97Var3);
        boolean z2 = !g97Var3.y.contains(t97Var3) && (!d97Var.v(t97Var3) || DesugarCollections.unmodifiableList(g97Var3.r.v).size() >= 2) && (!d97Var.v(t97Var3) || ((b = g97Var3.r.b(t97Var3)) != null && ((i97Var = (i97) b.a) == null || i97Var.c)));
        checkBox.setChecked(v);
        d97Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        d97Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = d97Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = d97Var.D;
        if (v && !d97Var.v.e()) {
            i2 = d97Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new a97(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new b97(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new d97(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new z87(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        w5c.e();
        return null;
    }
}
