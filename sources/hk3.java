// default package

import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import android.widget.TextView;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hk3 implements xca, gfa, kn2, ie9, fo4, w68, jw4, u9, dpe, tv5, aw5, r90, ud8, rv5, yr9, s78, id1, mc9, va4 {
    public final /* synthetic */ byte a;
    public Object b;

    public hk3(byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.b = new Bundle();
                break;
            default:
                this.b = Collections.newSetFromMap(new WeakHashMap());
                break;
        }
    }

    public static al6 z(Looper looper, Object obj, String str) {
        g4h.i(obj, "Listener must not be null");
        g4h.i(looper, "Looper must not be null");
        return new al6(looper, obj, str);
    }

    public final ClipDescription A() {
        return ((o26) this.b).getDescription();
    }

    public final void B() {
        bx7 bx7Var = (bx7) this.b;
        bx7Var.q = true;
        if (!bx7Var.i.isEmpty()) {
            bx7Var.b();
            return;
        }
        rj3 rj3Var = bx7Var.n;
        rj3Var.getClass();
        rj3Var.k();
    }

    @Override // yr9
    public final void B0() {
        at8 at8Var = (at8) this.b;
        at8Var.b.a.g();
        at8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = at8Var.O;
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.h2(true, true);
    }

    @Override // id1
    public final boolean C(String str, bd1 bd1Var) {
        return false;
    }

    @Override // gfa
    public final void D(vl3 vl3Var) {
        ((zp3) this.b).k5(vl3Var);
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        vj7 vj7Var = (vj7) this.b;
        t26 J0 = an.J0(w9fVar, false);
        vj7Var.d = J0;
        vj7Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
        vj7Var.I.requestLayout();
        return w9f.b;
    }

    @Override // yr9
    public final void F() {
        at8 at8Var = (at8) this.b;
        at8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new lg6(at8Var, (byte) 7)).setInterpolator(d93.h);
    }

    @Override // kn2
    public final boolean G(float f, float f2) {
        return ((sp3) this.b).i0.isInPreviewMode();
    }

    @Override // kn2
    public final boolean I(View view, float f, float f2) {
        return false;
    }

    public final void L(String str, Bitmap bitmap) {
        Integer num = (Integer) u67.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            po6.j(qz6.n("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // yr9
    public final void L0() {
        ((at8) this.b).x.setViewHidden(true);
    }

    public final void M(long j, String str) {
        Integer num = (Integer) u67.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.b).putLong(str, j);
        } else {
            po6.j(qz6.n("The ", str, " key cannot be used to put a long"));
        }
    }

    public final void N(String str, kk9 kk9Var) {
        Rating rating;
        float f = kk9Var.b;
        Integer num = (Integer) u67.c.get(str);
        if (num != null && num.intValue() != 3) {
            po6.j(qz6.n("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = kk9Var.c;
        if (rating2 == null) {
            boolean b = kk9Var.b();
            int i = kk9Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        kk9Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        kk9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, kk9Var.a());
                        kk9Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !kk9Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        kk9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            kk9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    @Override // ud8
    public final void N1(float f) {
        bt8 bt8Var = (bt8) this.b;
        rn8.e(bt8Var.u1).k(String.valueOf(p31.a.indexOf(bt8Var.A0.getCurrentBrush())), f);
        l0c l0cVar = bt8Var.p1;
        l0cVar.c = f;
        bt8Var.p0(l0cVar, null);
    }

    public final void O(String str, String str2) {
        Integer num = (Integer) u67.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            po6.j(qz6.n("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void P(CharSequence charSequence, String str) {
        Integer num = (Integer) u67.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        } else {
            po6.j(qz6.n("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    @Override // kn2
    public final boolean Q() {
        return false;
    }

    public final byte R() {
        int read = ((f81) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // dpe
    public final boolean S(int i) {
        return false;
    }

    @Override // yr9
    public final boolean T() {
        return true;
    }

    public final int U() {
        return ((R() & 255) << 24) | ((R() & 255) << 16) | ((R() & 255) << 8) | (R() & 255);
    }

    public final int V() {
        return ((R() & Byte.MAX_VALUE) << 21) | ((R() & Byte.MAX_VALUE) << 14) | ((R() & Byte.MAX_VALUE) << 7) | (R() & Byte.MAX_VALUE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // w68
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V0(Object obj) {
        Integer num = (Integer) obj;
        pq4 pq4Var = (pq4) this.b;
        Handler handler = pq4Var.E0;
        u04 u04Var = pq4Var.F0;
        handler.removeCallbacks(u04Var);
        int intValue = num.intValue();
        if (pq4Var.J0 != null) {
            int i = pq4Var.G0.w;
            Context n = pq4Var.n();
            Drawable drawable = null;
            if (n == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                int i2 = R.drawable.fingerprint_dialog_fp_icon;
                if (i != 0 || intValue != 1) {
                    if (i == 1 && intValue == 2) {
                        i2 = R.drawable.fingerprint_dialog_error;
                    } else {
                        if (i == 2) {
                        }
                        if (i == 1) {
                        }
                    }
                }
                drawable = n.getDrawable(i2);
            }
            if (drawable != null) {
                pq4Var.J0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    nq4.a(drawable);
                }
                pq4Var.G0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = pq4Var.K0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? pq4Var.H0 : pq4Var.I0);
        }
        handler.postDelayed(u04Var, 2000L);
    }

    public final void W(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((f81) this.b).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // id1
    public final String Y() {
        return null;
    }

    @Override // xca
    public final void a(float f) {
        switch (this.a) {
            case 1:
                im3 im3Var = (im3) this.b;
                hm3[] hm3VarArr = im3Var.f;
                if (f != 1.0f || hm3VarArr[1].getVisibility() == 0) {
                    if (im3Var.r) {
                        hm3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        hm3VarArr[1].setTranslationX(hm3VarArr[0].getMeasuredWidth() - (f * hm3VarArr[0].getMeasuredWidth()));
                    } else {
                        hm3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        hm3VarArr[1].setTranslationX((f * hm3VarArr[0].getMeasuredWidth()) - hm3VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        hm3 hm3Var = hm3VarArr[0];
                        hm3VarArr[0] = hm3VarArr[1];
                        hm3VarArr[1] = hm3Var;
                        hm3Var.setVisibility(8);
                        break;
                    }
                }
                break;
        }
    }

    @Override // dpe
    public final boolean b() {
        return true;
    }

    @Override // jw4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // xca
    public final void d(int i, boolean z) {
        switch (this.a) {
            case 1:
                im3 im3Var = (im3) this.b;
                hm3[] hm3VarArr = im3Var.f;
                if (hm3VarArr[0].f != i) {
                    im3Var.x = i == im3Var.e.getFirstTabId();
                    hm3 hm3Var = hm3VarArr[1];
                    hm3Var.f = i;
                    hm3Var.setVisibility(0);
                    im3Var.z0(true);
                    im3Var.r = z;
                    break;
                }
                break;
            default:
                x85 x85Var = (x85) this.b;
                if (x85Var.k2 != i) {
                    x85Var.n2 = true;
                    x85Var.k2 = i;
                    x85Var.c2.g();
                    x85Var.S1.O(true);
                    break;
                }
                break;
        }
    }

    @Override // r90
    public final void dismiss() {
        ((ap5) this.b).closeOpenMenuOverlay(true);
    }

    @Override // va4
    public final void e() {
        qub qubVar = (qub) this.b;
        qubVar.x0(null, true);
        if (qubVar.q0) {
            lvb lvbVar = qubVar.k2;
            lvbVar.g1.f.l();
            lvbVar.l0(-1, false, true);
            qubVar.q0 = false;
        }
        qubVar.I0(false);
    }

    @Override // gfa
    public final void finish() {
        Point point = an.q;
        if (point.x > point.y) {
            ((zp3) this.b).finishPreviewFragment();
        }
    }

    @Override // ud8
    public final float get() {
        bt8 bt8Var = (bt8) this.b;
        p31 currentBrush = bt8Var.A0.getCurrentBrush();
        int i = bt8Var.u1;
        return currentBrush == null ? rn8.e(i).i : rn8.e(i).f(String.valueOf(p31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // fo4
    public final float getBlurAngle() {
        return ((v17) this.b).t;
    }

    @Override // fo4
    public final float getBlurExcludeBlurSize() {
        return ((v17) this.b).s;
    }

    @Override // fo4
    public final PointF getBlurExcludePoint() {
        return ((v17) this.b).r;
    }

    @Override // fo4
    public final float getBlurExcludeSize() {
        return ((v17) this.b).q;
    }

    @Override // fo4
    public final int getBlurType() {
        return ((v17) this.b).n;
    }

    @Override // fo4
    public final float getContrastValue() {
        return w50.B(((v17) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // fo4
    public final float getEnhanceValue() {
        return ((v17) this.b).a / 100.0f;
    }

    @Override // fo4
    public final float getExposureValue() {
        return ((v17) this.b).c / 100.0f;
    }

    @Override // fo4
    public final float getFadeValue() {
        return ((v17) this.b).g / 100.0f;
    }

    @Override // fo4
    public final float getGrainValue() {
        return (((v17) this.b).m / 100.0f) * 0.04f;
    }

    @Override // fo4
    public final float getHighlightsValue() {
        return w50.A(((v17) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // kn2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // fo4
    public final float getSaturationValue() {
        float f = ((v17) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // fo4
    public final float getShadowsValue() {
        return w50.A(((v17) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // fo4
    public final float getSharpenValue() {
        return w50.B(((v17) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // fo4
    public final float getSoftenSkinValue() {
        return ((v17) this.b).b / 100.0f;
    }

    @Override // fo4
    public final int getTintHighlightsColor() {
        return ((v17) this.b).i;
    }

    @Override // fo4
    public final float getTintHighlightsIntensityValue() {
        return ((v17) this.b).i == 0 ? 0.0f : 0.5f;
    }

    @Override // fo4
    public final int getTintShadowsColor() {
        return ((v17) this.b).h;
    }

    @Override // fo4
    public final float getTintShadowsIntensityValue() {
        return ((v17) this.b).h == 0 ? 0.0f : 0.5f;
    }

    @Override // fo4
    public final float getVignetteValue() {
        return ((v17) this.b).l / 100.0f;
    }

    @Override // fo4
    public final float getWarmthValue() {
        return ((v17) this.b).e / 100.0f;
    }

    @Override // u9
    public final void j(Object obj) {
        t9 t9Var = (t9) obj;
        bz4 bz4Var = (bz4) this.b;
        xy4 xy4Var = (xy4) bz4Var.F.pollLast();
        if (xy4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = xy4Var.a;
        int i = xy4Var.b;
        yx4 q = bz4Var.c.q(str);
        if (q != null) {
            q.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // gfa
    public final void l(float f) {
        Point point = an.q;
        if (point.x > point.y) {
            ((zp3) this.b).movePreviewFragment(f);
        }
    }

    @Override // mc9
    public final void m() {
        ((h58) this.b).a();
    }

    @Override // fo4
    public final ByteBuffer n() {
        v17 v17Var = (v17) this.b;
        v17Var.p.c();
        return (ByteBuffer) v17Var.p.f;
    }

    @Override // r90
    public final void o(int i, int i2) {
        ap5 ap5Var = (ap5) this.b;
        ap5Var.Y = i;
        an.a4(ap5Var.b);
    }

    @Override // rv5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((lq6) this.b).m(location);
    }

    @Override // kn2
    public final void p(float f, float f2) {
        yw5 yw5Var;
        yw5Var = ((e) ((sp3) this.b).i0).parentLayout;
        ((ActionBarLayout) yw5Var).p();
    }

    @Override // xca
    public final boolean p1(int i, View view) {
        return false;
    }

    @Override // kn2
    public final boolean q() {
        return true;
    }

    @Override // jw4
    public final Cursor s(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override // id1
    public final void t(String str) {
        String c = g31.c(str);
        if (TextUtils.isEmpty(c)) {
            an.h3(new w07((byte) 4));
        } else {
            kq7.w1(((rz7) this.b).a).e2().a(c, null, new wo0((byte) 18));
        }
    }

    @Override // va4
    public final db4 v() {
        return ((qub) this.b).n0;
    }

    @Override // fo4
    public final boolean x() {
        return false;
    }

    @Override // fo4
    public final boolean y() {
        return !((v17) this.b).p.r();
    }

    @Override // yr9
    public final void H() {
    }

    @Override // yr9
    public final void J() {
    }

    @Override // dpe
    public final void T1() {
    }

    @Override // xca
    public final void f() {
    }

    @Override // dpe
    public final void k() {
    }

    @Override // id1
    public final void onDismiss() {
    }

    @Override // r90
    public final void r() {
    }

    @Override // kn2
    public final void u() {
    }

    @Override // kn2
    public final void w() {
    }

    private final void E(float f) {
    }

    @Override // id1
    public final void C0(xv7 xv7Var) {
    }

    @Override // dpe
    public final void X0(ArrayList arrayList) {
    }

    @Override // mc9
    public final void i(q58 q58Var) {
    }

    public /* synthetic */ hk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ hk3(byte b, boolean z) {
        this.a = b;
    }

    public hk3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 10;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public hk3(EditText editText) {
        this.a = (byte) 4;
        this.b = new sa7(editText);
    }

    public hk3(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 16;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new n26(uri, clipDescription, uri2);
        } else {
            this.b = new t63((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 17);
        }
    }

    @Override // kn2
    public final void g(float f, float f2) {
    }

    public hk3(Context context, Uri uri) {
        this.a = (byte) 8;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override // je9
    public final Object get() {
        return new tb4((ke9) ((zo4) this.b).b);
    }

    @Override // kn2
    public final void K(View view, float f, float f2) {
    }

    @Override // kn2
    public final void c(View view, float f, float f2) {
    }

    @Override // kn2
    public final void h(View view, float f, float f2) {
    }
}
