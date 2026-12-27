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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gk3 implements yba, hea, jn2, id9, eo4, i68, iw4, u9, one, rv5, yv5, r90, uc8, pv5, zq9, v68, hd1, nb9, ua4 {
    public final /* synthetic */ byte a;
    public Object b;

    public gk3(byte b) {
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

    public static yk6 z(Looper looper, Object obj, String str) {
        t2h.i(obj, "Listener must not be null");
        t2h.i(looper, "Looper must not be null");
        return new yk6(looper, obj, str);
    }

    public final ClipDescription A() {
        return ((m26) this.b).getDescription();
    }

    public final void B() {
        nw7 nw7Var = (nw7) this.b;
        nw7Var.q = true;
        if (!nw7Var.i.isEmpty()) {
            nw7Var.b();
            return;
        }
        qj3 qj3Var = nw7Var.n;
        qj3Var.getClass();
        qj3Var.k();
    }

    @Override // hd1
    public final boolean C(String str, ad1 ad1Var) {
        return false;
    }

    @Override // zq9
    public final void C0() {
        as8 as8Var = (as8) this.b;
        as8Var.b.a.a();
        as8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = as8Var.O;
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.h2(true, true);
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        hj7 hj7Var = (hj7) this.b;
        r26 J0 = an.J0(h8fVar, false);
        hj7Var.d = J0;
        hj7Var.J.setPadding(J0.a, J0.b, J0.c, J0.d);
        hj7Var.I.requestLayout();
        return h8f.b;
    }

    @Override // hea
    public final void D(ul3 ul3Var) {
        ((yp3) this.b).k5(ul3Var);
    }

    @Override // zq9
    public final void F() {
        as8 as8Var = (as8) this.b;
        as8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new jg6(as8Var, (byte) 7)).setInterpolator(c93.h);
    }

    @Override // jn2
    public final boolean G(float f, float f2) {
        return ((rp3) this.b).i0.isInPreviewMode();
    }

    @Override // jn2
    public final boolean I(View view, float f, float f2) {
        return false;
    }

    public final void L(String str, Bitmap bitmap) {
        Integer num = (Integer) g67.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            no6.j(cz6.n("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // zq9
    public final void L0() {
        ((as8) this.b).x.setViewHidden(true);
    }

    public final void M(long j, String str) {
        Integer num = (Integer) g67.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.b).putLong(str, j);
        } else {
            no6.j(cz6.n("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // uc8
    public final void M1(float f) {
        bs8 bs8Var = (bs8) this.b;
        rm8.e(bs8Var.u1).k(String.valueOf(o31.a.indexOf(bs8Var.A0.getCurrentBrush())), f);
        ezb ezbVar = bs8Var.p1;
        ezbVar.c = f;
        bs8Var.p0(ezbVar, null);
    }

    public final void N(String str, kj9 kj9Var) {
        Rating rating;
        float f = kj9Var.b;
        Integer num = (Integer) g67.c.get(str);
        if (num != null && num.intValue() != 3) {
            no6.j(cz6.n("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.b;
        Rating rating2 = kj9Var.c;
        if (rating2 == null) {
            boolean b = kj9Var.b();
            int i = kj9Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        kj9Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        kj9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, kj9Var.a());
                        kj9Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !kj9Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        kj9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            kj9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void O(String str, String str2) {
        Integer num = (Integer) g67.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            no6.j(cz6.n("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void P(CharSequence charSequence, String str) {
        Integer num = (Integer) g67.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, charSequence);
        } else {
            no6.j(cz6.n("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    @Override // jn2
    public final boolean Q() {
        return false;
    }

    public final byte R() {
        int read = ((e81) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // one
    public final boolean S(int i) {
        return false;
    }

    @Override // zq9
    public final boolean T() {
        return true;
    }

    public final int U() {
        return ((R() & 255) << 24) | ((R() & 255) << 16) | ((R() & 255) << 8) | (R() & 255);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // i68
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U0(Object obj) {
        Integer num = (Integer) obj;
        oq4 oq4Var = (oq4) this.b;
        Handler handler = oq4Var.E0;
        t04 t04Var = oq4Var.F0;
        handler.removeCallbacks(t04Var);
        int intValue = num.intValue();
        if (oq4Var.J0 != null) {
            int i = oq4Var.G0.w;
            Context n = oq4Var.n();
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
                oq4Var.J0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    mq4.a(drawable);
                }
                oq4Var.G0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = oq4Var.K0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? oq4Var.H0 : oq4Var.I0);
        }
        handler.postDelayed(t04Var, 2000L);
    }

    public final int V() {
        return ((R() & Byte.MAX_VALUE) << 21) | ((R() & Byte.MAX_VALUE) << 14) | ((R() & Byte.MAX_VALUE) << 7) | (R() & Byte.MAX_VALUE);
    }

    public final void W(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((e81) this.b).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // hd1
    public final String X() {
        return null;
    }

    @Override // yba, one
    public final void a(float f) {
        switch (this.a) {
            case 1:
                hm3 hm3Var = (hm3) this.b;
                gm3[] gm3VarArr = hm3Var.f;
                if (f != 1.0f || gm3VarArr[1].getVisibility() == 0) {
                    if (hm3Var.r) {
                        gm3VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                        gm3VarArr[1].setTranslationX(gm3VarArr[0].getMeasuredWidth() - (f * gm3VarArr[0].getMeasuredWidth()));
                    } else {
                        gm3VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                        gm3VarArr[1].setTranslationX((f * gm3VarArr[0].getMeasuredWidth()) - gm3VarArr[0].getMeasuredWidth());
                    }
                    if (f == 1.0f) {
                        gm3 gm3Var = gm3VarArr[0];
                        gm3VarArr[0] = gm3VarArr[1];
                        gm3VarArr[1] = gm3Var;
                        gm3Var.setVisibility(8);
                        break;
                    }
                }
                break;
        }
    }

    @Override // one
    public final boolean b() {
        return true;
    }

    @Override // iw4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // yba, one
    public final void d(int i, boolean z) {
        switch (this.a) {
            case 1:
                hm3 hm3Var = (hm3) this.b;
                gm3[] gm3VarArr = hm3Var.f;
                if (gm3VarArr[0].f != i) {
                    hm3Var.x = i == hm3Var.e.getFirstTabId();
                    gm3 gm3Var = gm3VarArr[1];
                    gm3Var.f = i;
                    gm3Var.setVisibility(0);
                    hm3Var.z0(true);
                    hm3Var.r = z;
                    break;
                }
                break;
            default:
                w85 w85Var = (w85) this.b;
                if (w85Var.k2 != i) {
                    w85Var.n2 = true;
                    w85Var.k2 = i;
                    w85Var.c2.g();
                    w85Var.S1.O(true);
                    break;
                }
                break;
        }
    }

    @Override // r90
    public final void dismiss() {
        ((yo5) this.b).closeOpenMenuOverlay(true);
    }

    @Override // ua4
    public final void e() {
        rtb rtbVar = (rtb) this.b;
        rtbVar.x0(null, true);
        if (rtbVar.q0) {
            nub nubVar = rtbVar.k2;
            nubVar.g1.f.l();
            nubVar.l0(-1, false, true);
            rtbVar.q0 = false;
        }
        rtbVar.I0(false);
    }

    @Override // hea
    public final void finish() {
        Point point = an.q;
        if (point.x > point.y) {
            ((yp3) this.b).finishPreviewFragment();
        }
    }

    @Override // uc8
    public final float get() {
        bs8 bs8Var = (bs8) this.b;
        o31 currentBrush = bs8Var.A0.getCurrentBrush();
        int i = bs8Var.u1;
        return currentBrush == null ? rm8.e(i).i : rm8.e(i).f(String.valueOf(o31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // eo4
    public final float getBlurAngle() {
        return ((h17) this.b).t;
    }

    @Override // eo4
    public final float getBlurExcludeBlurSize() {
        return ((h17) this.b).s;
    }

    @Override // eo4
    public final PointF getBlurExcludePoint() {
        return ((h17) this.b).r;
    }

    @Override // eo4
    public final float getBlurExcludeSize() {
        return ((h17) this.b).q;
    }

    @Override // eo4
    public final int getBlurType() {
        return ((h17) this.b).n;
    }

    @Override // eo4
    public final float getContrastValue() {
        return w50.B(((h17) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // eo4
    public final float getEnhanceValue() {
        return ((h17) this.b).a / 100.0f;
    }

    @Override // eo4
    public final float getExposureValue() {
        return ((h17) this.b).c / 100.0f;
    }

    @Override // eo4
    public final float getFadeValue() {
        return ((h17) this.b).g / 100.0f;
    }

    @Override // eo4
    public final float getGrainValue() {
        return (((h17) this.b).m / 100.0f) * 0.04f;
    }

    @Override // eo4
    public final float getHighlightsValue() {
        return w50.A(((h17) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // jn2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // eo4
    public final float getSaturationValue() {
        float f = ((h17) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // eo4
    public final float getShadowsValue() {
        return w50.A(((h17) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // eo4
    public final float getSharpenValue() {
        return w50.B(((h17) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // eo4
    public final float getSoftenSkinValue() {
        return ((h17) this.b).b / 100.0f;
    }

    @Override // eo4
    public final int getTintHighlightsColor() {
        return ((h17) this.b).i;
    }

    @Override // eo4
    public final float getTintHighlightsIntensityValue() {
        return ((h17) this.b).i == 0 ? 0.0f : 0.5f;
    }

    @Override // eo4
    public final int getTintShadowsColor() {
        return ((h17) this.b).h;
    }

    @Override // eo4
    public final float getTintShadowsIntensityValue() {
        return ((h17) this.b).h == 0 ? 0.0f : 0.5f;
    }

    @Override // eo4
    public final float getVignetteValue() {
        return ((h17) this.b).l / 100.0f;
    }

    @Override // eo4
    public final float getWarmthValue() {
        return ((h17) this.b).e / 100.0f;
    }

    @Override // u9
    public final void j(Object obj) {
        t9 t9Var = (t9) obj;
        az4 az4Var = (az4) this.b;
        wy4 wy4Var = (wy4) az4Var.F.pollLast();
        if (wy4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = wy4Var.a;
        int i = wy4Var.b;
        xx4 q = az4Var.c.q(str);
        if (q != null) {
            q.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // hea
    public final void l(float f) {
        Point point = an.q;
        if (point.x > point.y) {
            ((yp3) this.b).movePreviewFragment(f);
        }
    }

    @Override // nb9
    public final void m() {
        ((t48) this.b).a();
    }

    @Override // eo4
    public final ByteBuffer n() {
        h17 h17Var = (h17) this.b;
        h17Var.p.c();
        return (ByteBuffer) h17Var.p.f;
    }

    @Override // r90
    public final void o(int i, int i2) {
        yo5 yo5Var = (yo5) this.b;
        yo5Var.Y = i;
        an.a4(yo5Var.b);
    }

    @Override // yba
    public final boolean o1(int i, View view) {
        return false;
    }

    @Override // pv5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((jq6) this.b).m(location);
    }

    @Override // jn2
    public final void p(float f, float f2) {
        ww5 ww5Var;
        ww5Var = ((e) ((rp3) this.b).i0).parentLayout;
        ((ActionBarLayout) ww5Var).p();
    }

    @Override // jn2
    public final boolean q() {
        return true;
    }

    @Override // iw4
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

    @Override // hd1
    public final void t(String str) {
        String c = f31.c(str);
        if (TextUtils.isEmpty(c)) {
            an.h3(new i07((byte) 4));
        } else {
            wp7.w1(((dz7) this.b).a).e2().a(c, null, new wo0((byte) 18));
        }
    }

    @Override // ua4
    public final cb4 v() {
        return ((rtb) this.b).n0;
    }

    @Override // eo4
    public final boolean x() {
        return false;
    }

    @Override // eo4
    public final boolean y() {
        return !((h17) this.b).p.r();
    }

    @Override // zq9
    public final void H() {
    }

    @Override // zq9
    public final void J() {
    }

    @Override // one
    public final void T1() {
    }

    @Override // yba
    public final void f() {
    }

    @Override // one
    public final void k() {
    }

    @Override // hd1
    public final void onDismiss() {
    }

    @Override // r90
    public final void r() {
    }

    @Override // jn2
    public final void u() {
    }

    @Override // jn2
    public final void w() {
    }

    private final void E(float f) {
    }

    @Override // hd1
    public final void B0(jv7 jv7Var) {
    }

    @Override // one
    public final void W0(ArrayList arrayList) {
    }

    @Override // nb9
    public final void i(c58 c58Var) {
    }

    public /* synthetic */ gk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ gk3(byte b, boolean z) {
        this.a = b;
    }

    public gk3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 10;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public gk3(EditText editText) {
        this.a = (byte) 4;
        this.b = new ea7(editText);
    }

    public gk3(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 16;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new l26(uri, clipDescription, uri2);
        } else {
            this.b = new s63((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 17);
        }
    }

    @Override // jn2
    public final void g(float f, float f2) {
    }

    public gk3(Context context, Uri uri) {
        this.a = (byte) 8;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override // jd9
    public final Object get() {
        return new sb4((kd9) ((yo4) this.b).b);
    }

    @Override // jn2
    public final void K(View view, float f, float f2) {
    }

    @Override // jn2
    public final void c(View view, float f, float f2) {
    }

    @Override // jn2
    public final void h(View view, float f, float f2) {
    }
}
