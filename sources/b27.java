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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b27 extends lg9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public z17 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final /* synthetic */ d27 x;

    public b27(d27 d27Var) {
        this.x = d27Var;
        Context context = d27Var.E;
        this.d = LayoutInflater.from(context);
        this.e = x4f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = x4f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = x4f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = x4f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        this.s = context.getResources().getInteger(R.integer.mr_cast_volume_slider_layout_animation_duration_ms);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override // lg9
    public final void A(hh9 hh9Var) {
        this.x.M.values().remove(hh9Var);
    }

    public final void D(int i, View view) {
        b17 b17Var = new b17(i, view.getLayoutParams().height, view, (byte) 1);
        b17Var.setAnimationListener(new he(this, (byte) 2));
        b17Var.setDuration(this.s);
        b17Var.setInterpolator(this.w);
        view.startAnimation(b17Var);
    }

    public final Drawable E(p27 p27Var) {
        Uri uri = p27Var.f;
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
        int i = p27Var.n;
        return i != 1 ? i != 2 ? p27Var.e() ? this.n : this.e : this.h : this.f;
    }

    public final void F() {
        f27 f27Var;
        d27 d27Var = this.x;
        ArrayList arrayList = d27Var.y;
        arrayList.clear();
        ArrayList arrayList2 = d27Var.w;
        ArrayList arrayList3 = new ArrayList();
        o27 o27Var = d27Var.r.a;
        r27.b();
        for (p27 p27Var : DesugarCollections.unmodifiableList(o27Var.b)) {
            pd3 b = d27Var.r.b(p27Var);
            if (b != null && (f27Var = (f27) b.b) != null && f27Var.d) {
                arrayList3.add(p27Var);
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
        d27 d27Var = this.x;
        ArrayList arrayList2 = d27Var.x;
        Context context = d27Var.E;
        ArrayList arrayList3 = d27Var.w;
        this.r = new z17(d27Var.r, 1);
        ArrayList arrayList4 = d27Var.s;
        boolean z = false;
        if (arrayList4.isEmpty()) {
            arrayList.add(new z17(d27Var.r, 3));
        } else {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new z17((p27) obj, 3));
            }
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                p27 p27Var = (p27) obj2;
                if (!arrayList4.contains(p27Var)) {
                    if (!z2) {
                        d27Var.r.getClass();
                        g27 a = p27.a();
                        String j = a != null ? a.j() : null;
                        if (TextUtils.isEmpty(j)) {
                            j = context.getString(R.string.mr_dialog_groupable_header);
                        }
                        arrayList.add(new z17(j, 2));
                        z2 = true;
                    }
                    arrayList.add(new z17(p27Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                p27 p27Var2 = (p27) obj3;
                p27 p27Var3 = d27Var.r;
                if (p27Var3 != p27Var2) {
                    if (!z) {
                        p27Var3.getClass();
                        g27 a2 = p27.a();
                        String k = a2 != null ? a2.k() : null;
                        if (TextUtils.isEmpty(k)) {
                            k = context.getString(R.string.mr_dialog_transferable_header);
                        }
                        arrayList.add(new z17(k, 2));
                        z = true;
                    }
                    arrayList.add(new z17(p27Var2, 4));
                }
            }
        }
        F();
    }

    @Override // lg9
    public final int b() {
        return this.c.size() + 1;
    }

    @Override // lg9
    public final int d(int i) {
        z17 z17Var;
        if (i == 0) {
            z17Var = this.r;
        } else {
            z17Var = (z17) this.c.get(i - 1);
        }
        return z17Var.b;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        pd3 b;
        f27 f27Var;
        ArrayList arrayList = this.c;
        byte b2 = (i == 0 ? this.r : (z17) arrayList.get(i - 1)).b;
        boolean z = true;
        z17 z17Var = i == 0 ? this.r : (z17) arrayList.get(i - 1);
        d27 d27Var = this.x;
        int i2 = 0;
        if (b2 == 1) {
            d27Var.M.put(((p27) z17Var.a).c, (v17) hh9Var);
            x17 x17Var = (x17) hh9Var;
            View view = x17Var.a;
            d27 d27Var2 = x17Var.B.x;
            if (d27Var2.j0 && DesugarCollections.unmodifiableList(d27Var2.r.v).size() > 1) {
                i2 = x17Var.A;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i2;
            view.setLayoutParams(layoutParams);
            p27 p27Var = (p27) z17Var.a;
            x17Var.t(p27Var);
            x17Var.z.setText(p27Var.d);
            return;
        }
        if (b2 == 2) {
            ((y17) hh9Var).v.setText(z17Var.a.toString());
            return;
        }
        if (b2 != 3) {
            if (b2 != 4) {
                vrb.a();
                return;
            }
            w17 w17Var = (w17) hh9Var;
            View view2 = w17Var.v;
            p27 p27Var2 = (p27) z17Var.a;
            w17Var.A = p27Var2;
            ImageView imageView = w17Var.w;
            imageView.setVisibility(0);
            w17Var.x.setVisibility(4);
            b27 b27Var = w17Var.B;
            List unmodifiableList = DesugarCollections.unmodifiableList(b27Var.x.r.v);
            view2.setAlpha((unmodifiableList.size() == 1 && unmodifiableList.get(0) == p27Var2) ? w17Var.z : 1.0f);
            view2.setOnClickListener(new h6(w17Var, (byte) 11));
            imageView.setImageDrawable(b27Var.E(p27Var2));
            w17Var.y.setText(p27Var2.d);
            return;
        }
        d27Var.M.put(((p27) z17Var.a).c, (v17) hh9Var);
        a27 a27Var = (a27) hh9Var;
        float f = a27Var.F;
        h6 h6Var = a27Var.H;
        ImageView imageView2 = a27Var.A;
        View view3 = a27Var.z;
        CheckBox checkBox = a27Var.E;
        p27 p27Var3 = (p27) z17Var.a;
        b27 b27Var2 = a27Var.I;
        d27 d27Var3 = b27Var2.x;
        if (p27Var3 == d27Var3.r && DesugarCollections.unmodifiableList(p27Var3.v).size() > 0) {
            Iterator it = DesugarCollections.unmodifiableList(p27Var3.v).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p27 p27Var4 = (p27) it.next();
                if (!d27Var3.w.contains(p27Var4)) {
                    p27Var3 = p27Var4;
                    break;
                }
            }
        }
        a27Var.t(p27Var3);
        imageView2.setImageDrawable(b27Var2.E(p27Var3));
        a27Var.C.setText(p27Var3.d);
        checkBox.setVisibility(0);
        boolean v = a27Var.v(p27Var3);
        boolean z2 = !d27Var3.y.contains(p27Var3) && (!a27Var.v(p27Var3) || DesugarCollections.unmodifiableList(d27Var3.r.v).size() >= 2) && (!a27Var.v(p27Var3) || ((b = d27Var3.r.b(p27Var3)) != null && ((f27Var = (f27) b.b) == null || f27Var.c)));
        checkBox.setChecked(v);
        a27Var.B.setVisibility(4);
        imageView2.setVisibility(0);
        view3.setEnabled(z2);
        checkBox.setEnabled(z2);
        a27Var.w.setEnabled(z2 || v);
        MediaRouteVolumeSlider mediaRouteVolumeSlider = a27Var.x;
        if (!z2 && !v) {
            z = false;
        }
        mediaRouteVolumeSlider.setEnabled(z);
        view3.setOnClickListener(h6Var);
        checkBox.setOnClickListener(h6Var);
        RelativeLayout relativeLayout = a27Var.D;
        if (v && !a27Var.v.e()) {
            i2 = a27Var.G;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        layoutParams2.height = i2;
        relativeLayout.setLayoutParams(layoutParams2);
        view3.setAlpha((z2 || v) ? 1.0f : f);
        checkBox.setAlpha((z2 || !v) ? 1.0f : f);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i == 1) {
            return new x17(this, layoutInflater.inflate(R.layout.mr_cast_group_volume_item, viewGroup, false));
        }
        if (i == 2) {
            return new y17(layoutInflater.inflate(R.layout.mr_cast_header_item, viewGroup, false));
        }
        if (i == 3) {
            return new a27(this, layoutInflater.inflate(R.layout.mr_cast_route_item, viewGroup, false));
        }
        if (i == 4) {
            return new w17(this, layoutInflater.inflate(R.layout.mr_cast_group_item, viewGroup, false));
        }
        vrb.a();
        return null;
    }
}
