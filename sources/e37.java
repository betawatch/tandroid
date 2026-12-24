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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class e37 extends gi9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public c37 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ g37 x;

    public e37(g37 g37Var) {
        this.x = g37Var;
        Context context = g37Var.E;
        this.d = LayoutInflater.from(context);
        this.e = e8f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = e8f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = e8f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = e8f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        this.x.M.values().remove(cj9Var);
    }

    public final void D(int i, View view) {
        e27 e27Var = new e27(i, view.getLayoutParams().height, view, (byte) 1);
        e27Var.setAnimationListener(new he(this, (byte) 2));
        e27Var.setDuration(this.s);
        e27Var.setInterpolator(this.w);
        view.startAnimation(e27Var);
    }

    public final Drawable E(s37 s37Var) {
        Uri uri = s37Var.f;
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
        int i = s37Var.n;
        return i != 1 ? i != 2 ? s37Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        i37 i37Var;
        g37 g37Var = this.x;
        ArrayList arrayList = g37Var.y;
        arrayList.clear();
        ArrayList arrayList2 = g37Var.w;
        ArrayList arrayList3 = new ArrayList();
        r37 r37Var = g37Var.r.a;
        u37.b();
        for (s37 s37Var : DesugarCollections.unmodifiableList(r37Var.b)) {
            en4 b = g37Var.r.b(s37Var);
            if (b != null && (i37Var = (i37) b.b) != null && i37Var.d) {
                arrayList3.add(s37Var);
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
        g37 g37Var = this.x;
        ArrayList arrayList2 = g37Var.x;
        Context context = g37Var.E;
        ArrayList arrayList3 = g37Var.w;
        this.r = new c37(g37Var.r, 1);
        ArrayList arrayList4 = g37Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new c37(g37Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new c37((s37) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                s37 s37Var = (s37) obj2;
                if (!arrayList4.contains(s37Var)) {
                    if (!z2) {
                        g37Var.r.getClass();
                        j37 a = s37.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new c37(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new c37(s37Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                s37 s37Var2 = (s37) obj3;
                s37 s37Var3 = g37Var.r;
                if (s37Var3 != s37Var2) {
                    if (!z) {
                        s37Var3.getClass();
                        j37 a2 = s37.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new c37(k, 2));
                        z = true;
                    }
                    arrayList.add(new c37(s37Var2, 4));
                }
            }
        }
        F();
    }

    @Override // gi9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // gi9
    public final int d(int i) {
        c37 c37Var;
        if (i == 0) {
            c37Var = this.r;
        } else {
            c37Var = (c37) this.c.get(i - 1);
        }
        return c37Var.b;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        en4 b;
        i37 i37Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (c37) arrayList.get(i - 1)).b;
        boolean z = true;
        c37 c37Var = i == 0 ? this.r : (c37) arrayList.get(i - 1);
        g37 g37Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            g37Var.M.put(((s37) c37Var.a).c, (y27) cj9Var);
            a37 a37Var = (a37) cj9Var;
            View view = a37Var.a;
            g37 g37Var2 = a37Var.B.x;
            if (g37Var2.j0 && DesugarCollections.unmodifiableList(g37Var2.r.v).size() > 1) {
                i2 = a37Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            s37 s37Var = (s37) c37Var.a;
            a37Var.t(s37Var);
            a37Var.z.setText(s37Var.d);
            return;
        }
        if (b2 == 2) {
            ((b37) cj9Var).v.setText(c37Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                cub.a();
                return;
            }
            z27 z27Var = (z27) cj9Var;
            View view2 = z27Var.v;
            s37 s37Var2 = (s37) c37Var.a;
            z27Var.A = s37Var2;
            ImageView imageView = z27Var.w;
            imageView.setVisibility(0);
            z27Var.x.setVisibility(4);
            e37 e37Var = z27Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(e37Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == s37Var2) ? z27Var.z : 1.0f);
            view2.setOnClickListener(new h6(z27Var, (byte) 11));
            imageView.setImageDrawable(e37Var.E(s37Var2));
            z27Var.y.setText(s37Var2.d);
            return;
        }
        g37Var.M.put(((s37) c37Var.a).c, (y27) cj9Var);
        d37 d37Var = (d37) cj9Var;
        float f = d37Var.F;
        h6 h6Var = d37Var.H;
        ImageView imageView2 = d37Var.A;
        View view3 = d37Var.z;
        CheckBox checkBox = d37Var.E;
        s37 s37Var3 = (s37) c37Var.a;
        e37 e37Var2 = d37Var.I;
        g37 g37Var3 = e37Var2.x;
        if (s37Var3 == g37Var3.r && DesugarCollections.unmodifiableList(s37Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(s37Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                s37 s37Var4 = (s37) it.next();
                if (!g37Var3.w.contains(s37Var4)) {
                    s37Var3 = s37Var4;
                    break;
                }
            }
        }
        d37Var.t(s37Var3);
        imageView2.setImageDrawable(e37Var2.E(s37Var3));
        d37Var.C.setText(s37Var3.d);
        checkBox.setVisibility(0);
        boolean v = d37Var.v(s37Var3);
        boolean z2 = !g37Var3.y.contains(s37Var3) && (!d37Var.v(s37Var3) || DesugarCollections.unmodifiableList(g37Var3.r.v).size() >= 2) && (!d37Var.v(s37Var3) || ((b = g37Var3.r.b(s37Var3)) != null && ((i37Var = (i37) b.b) == null || i37Var.c)));
        checkBox.setChecked(v);
        d37Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        d37Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = d37Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = d37Var.D;
        if (v && !d37Var.v.e()) {
            i2 = d37Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new a37(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new b37(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new d37(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new z27(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        cub.a();
        return null;
    }
}
