// default package

import android.animation.AnimatorSet;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ul4 implements fz7, mr4, u9, je6, eha, ez4, ir6, o7a, l4a, mob, yb1, a49, rm8, v63, vh8, soc, h31 {
    public final /* synthetic */ byte a;
    public final Object b;

    public ul4(Context context, r37 r37Var) {
        this.a = (byte) 18;
        q37 q37Var = ((h37) r37Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new bv6(context, q37Var);
        } else {
            this.b = new av6(context, q37Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // fz7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A2(Object obj) {
        Integer num = (Integer) obj;
        yl4 yl4Var = (yl4) this.b;
        Handler handler = yl4Var.B0;
        bx3 bx3Var = yl4Var.C0;
        handler.removeCallbacks(bx3Var);
        int intValue = num.intValue();
        if (yl4Var.G0 != null) {
            int i = yl4Var.D0.w;
            Context n = yl4Var.n();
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
                yl4Var.G0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    wl4.a(drawable);
                }
                yl4Var.D0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = yl4Var.H0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? yl4Var.E0 : yl4Var.F0);
        }
        handler.postDelayed(bx3Var, 2000L);
    }

    @Override // ez4
    public final void B() {
        xr1 xr1Var = (xr1) this.b;
        View view = xr1Var.a;
        if (view != null) {
            view.setPressed(false);
            xr1Var.a.setSelected(false);
        }
        View view2 = xr1Var.n;
        if (view2 == null || xr1Var.d) {
            return;
        }
        view2.callOnClick();
        xr1Var.d = true;
    }

    public final void C(HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue());
        }
        ((SharedPreferences) this.b).edit().putString("market_search_collections", sb.toString()).apply();
    }

    @Override // yb1
    public final void I(String str) {
        String c = v11.c(str);
        if (TextUtils.isEmpty(c)) {
            bm.f3(new in6((byte) 6));
        } else {
            ij7.s1(((bs7) this.b).a).a2().a(c, null, new jn0((byte) 18));
        }
    }

    @Override // v63
    public final void O0() {
        wg8 wg8Var = ((xg8) this.b).a;
        if (wg8Var != null) {
            ((hj8) wg8Var).a.f0.invalidate();
        }
    }

    @Override // l4a
    public final ro6 S0() {
        return null;
    }

    @Override // l4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // eha
    public final void c(fha fhaVar) {
        dn5 dn5Var = (dn5) this.b;
        dn5Var.H.c(dn5Var);
    }

    @Override // yb1
    public final String c1() {
        return null;
    }

    @Override // mr4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // vh8
    public final void d() {
        ei8 ei8Var = (ei8) this.b;
        ei8Var.a.d0();
        ei8Var.b.d0();
    }

    @Override // ir6
    public final Object e(Object obj, Object obj2) {
        return ((aw4) this.b).apply(obj2);
    }

    @Override // je6
    public final void e2(int i, int i2) {
        ((fg9) this.b).n(i, i2, null);
    }

    @Override // a49
    public final void f() {
        ((rx7) this.b).a();
    }

    @Override // u9
    public final void g(Object obj) {
        t9 t9Var = (t9) obj;
        fu4 fu4Var = (fu4) this.b;
        bu4 bu4Var = (bu4) fu4Var.F.pollLast();
        if (bu4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = bu4Var.a;
        int i = bu4Var.b;
        bt4 y = fu4Var.c.y(str);
        if (y != null) {
            y.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // v63
    public final void g2(boolean z) {
        wg8 wg8Var = ((xg8) this.b).a;
        if (wg8Var != null) {
            ((hj8) wg8Var).b(z);
        }
    }

    @Override // o7a
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        i93 i93Var = (i93) this.b;
        sb.append((Object) i93Var.a.getText());
        sb.append(" ");
        sb.append((Object) i93Var.b.getText());
        return sb.toString();
    }

    @Override // rm8
    public final void h(xa7 xa7Var) {
        ((xlb) ((bf8) this.b).r1).f(true);
    }

    @Override // yb1
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    @Override // mob
    public final /* synthetic */ cob i(int i, int i2, byte[] bArr) {
        return ms9.c(this, bArr, i2);
    }

    @Override // soc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // h31
    public final void j(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        ((nm8) this.b).g(true, s21Var, ct0Var, p62Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // o7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        i93 i93Var = (i93) this.b;
        if (f <= 0.25f) {
            B = o40.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = o40.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    i93Var.b.setText(fi6.a0("AutodownloadSizeLimitUpTo", null, 2131753758, bm.j0(j, false, false)));
                    i93Var.d = j;
                    tub[] tubVarArr = i93Var.h;
                    AnimatorSet[] animatorSetArr = i93Var.n;
                    i2 = i93Var.e;
                    i3 = i93Var.r.videosRow;
                    if (i2 != i3) {
                        i93Var.f.setText(fi6.a0("AutoDownloadPreloadVideoInfo", null, 2131753796, bm.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != tubVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            tubVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new zi2(i93Var, (byte) 6));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = o40.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        i93Var.b.setText(fi6.a0("AutodownloadSizeLimitUpTo", null, 2131753758, bm.j0(j2, false, false)));
        i93Var.d = j2;
        tub[] tubVarArr2 = i93Var.h;
        AnimatorSet[] animatorSetArr2 = i93Var.n;
        i2 = i93Var.e;
        i3 = i93Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // mob
    public final void l(byte[] bArr, int i, int i2, lob lobVar, ew2 ew2Var) {
        h73 a;
        p68 p68Var = (p68) this.b;
        p68Var.L(i2 + i, bArr);
        p68Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (p68Var.a() > 0) {
            a7f.e("Incomplete Mp4Webvtt Top Level box header found.", p68Var.a() >= 8);
            int m = p68Var.m() - 8;
            if (p68Var.m() == 1987343459) {
                CharSequence charSequence = null;
                g73 g73Var = null;
                while (m > 0) {
                    a7f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = p68Var.m();
                    int m3 = p68Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = p68Var.a;
                    int i4 = p68Var.b;
                    String str = gmc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    p68Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        jad jadVar = new jad();
                        kad.e(str2, jadVar);
                        g73Var = jadVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = kad.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (g73Var != null) {
                    g73Var.a = charSequence;
                    g73Var.b = null;
                    a = g73Var.a();
                } else {
                    Pattern pattern = kad.a;
                    jad jadVar2 = new jad();
                    jadVar2.c = charSequence;
                    a = jadVar2.a().a();
                }
                arrayList.add(a);
            } else {
                p68Var.O(m);
            }
        }
        ew2Var.accept(new k73(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // je6
    public final void l1(int i, int i2) {
        ((fg9) this.b).q(i, i2);
    }

    @Override // l4a
    public final void l2(ArrayList arrayList) {
        t77 t77Var = (t77) this.b;
        String str = t77Var.a0;
        if (str != null) {
            t77Var.U(str, t77Var.d0, t77Var.e0, t77Var.c0, t77Var.b0);
        }
    }

    public final g07 m() {
        g07 g07Var = (g07) this.b;
        if (g07Var.a == null) {
            ei6.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(g07Var.d) && g07Var.d < 0.0d) {
            ei6.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(g07Var.e)) {
            ei6.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(g07Var.f) && g07Var.f >= 0.0d) {
            return g07Var;
        }
        ei6.j("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // rm8
    public final TextureView m0() {
        return null;
    }

    @Override // vh8
    public final void n(String str) {
        ((ei8) this.b).n0(str);
    }

    @Override // h31
    public final void o(i31 i31Var, s21 s21Var, t21 t21Var, dx dxVar) {
        ((nm8) this.b).g(false, s21Var, t21Var, dxVar);
    }

    @Override // ez4
    public final boolean onDown(MotionEvent motionEvent) {
        xr1 xr1Var = (xr1) this.b;
        View view = xr1Var.a;
        if (view != null) {
            view.setPressed(true);
            xr1Var.a.setSelected(true);
            xr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // ez4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // ez4
    public final void onLongPress(MotionEvent motionEvent) {
        xr1 xr1Var = (xr1) this.b;
        gw1 gw1Var = xr1Var.x;
        if (xr1Var.a != null) {
            gw1Var.i9 = oe0.b(gw1Var, xr1Var.w, gw1Var.l6, gw1Var.c(), gw1Var.Ga);
            o8 o8Var = gw1Var.i9;
            if (o8Var != null) {
                xr1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(xr1Var, (byte) 3));
                gw1Var.A0.H0();
                gw1Var.C0.R = false;
                ImageView imageView = xr1Var.w;
                gw1Var.Lb(imageView);
                gw1Var.x6(false, imageView != gw1Var.y1, 0.3f);
                gw1Var.D7(false);
                st1 st1Var = gw1Var.O3;
                if (st1Var != null) {
                    st1Var.d(1, true);
                }
                UndoView undoView = gw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var == null || ws1Var.getEditField() == null) {
                    return;
                }
                gw1Var.a0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // ez4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // ez4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        xr1 xr1Var = (xr1) this.b;
        if (xr1Var.e || (view = xr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        xr1Var.e = true;
        return true;
    }

    @Override // mob
    public final int p() {
        return 2;
    }

    @Override // o7a
    public final int p0() {
        return 0;
    }

    public final void q(long j) {
        HashMap r = r();
        Integer num = (Integer) r.get(Long.valueOf(j));
        r.put(Long.valueOf(j), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        C(r);
    }

    @Override // je6
    public final void q0(int i, int i2) {
        ((fg9) this.b).p(i, i2);
    }

    @Override // v63
    public final void q1(boolean z) {
        ((xg8) this.b).c.setAspectLock(z);
    }

    public final HashMap r() {
        HashMap hashMap = new HashMap();
        String string = ((SharedPreferences) this.b).getString("market_search_collections", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                int indexOf = str.indexOf(58);
                if (indexOf > 0) {
                    try {
                        hashMap.put(Long.valueOf(Long.parseLong(str.substring(0, indexOf))), Integer.valueOf(Integer.parseInt(str.substring(indexOf + 1))));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashMap;
    }

    @Override // v63
    public final void r2() {
        wg8 wg8Var = ((xg8) this.b).a;
        if (wg8Var != null) {
            PhotoViewer photoViewer = ((hj8) wg8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override // l4a
    public final void s(int i) {
        ((t77) this.b).f();
    }

    @Override // mr4
    public final Cursor t(Uri uri, String[] strArr, String[] strArr2) {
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

    public final String u(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            f36 f36Var = (f36) this.b;
            l36 l36Var = new l36(stringWriter, f36Var.a, f36Var.b, f36Var.c, f36Var.d);
            l36Var.h(obj);
            l36Var.j();
            l36Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // l4a
    public final ro6 u1() {
        return null;
    }

    public final ClipDescription v() {
        return ((pw5) this.b).getDescription();
    }

    public final void w() {
        dn5 dn5Var = (dn5) this.b;
        int i = dn5Var.I - 1;
        dn5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (co5 co5Var : dn5Var.K) {
            co5Var.b();
            i2 += co5Var.Z.a;
        }
        sbc[] sbcVarArr = new sbc[i2];
        int i3 = 0;
        for (co5 co5Var2 : dn5Var.K) {
            co5Var2.b();
            int i4 = co5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                co5Var2.b();
                sbcVarArr[i3] = co5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        dn5Var.J = new tbc(sbcVarArr);
        dn5Var.H.a(dn5Var);
    }

    @Override // rm8
    public final void w0(xa7 xa7Var) {
        ((xlb) ((bf8) this.b).r1).f(false);
    }

    public final ArrayList x() {
        ArrayList arrayList = new ArrayList();
        String string = ((SharedPreferences) this.b).getString("market_search_recent", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\n")) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final void y(String str) {
        ArrayList x = x();
        boolean z = false;
        for (int size = x.size() - 1; size >= 0; size--) {
            if (((String) x.get(size)).equalsIgnoreCase(str)) {
                x.remove(size);
                z = true;
            }
        }
        if (z) {
            ((SharedPreferences) this.b).edit().putString("market_search_recent", TextUtils.join("\n", x)).apply();
        }
    }

    @Override // je6
    public final void z(int i, int i2) {
        ((fg9) this.b).j(i, i2);
    }

    @Override // o7a
    public final void A() {
    }

    @Override // yb1
    public final void onDismiss() {
    }

    @Override // mob
    public final void reset() {
    }

    @Override // yb1
    public final void P1(oo7 oo7Var) {
    }

    @Override // a49
    public final void b(zx7 zx7Var) {
    }

    public ul4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new p68();
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    public ul4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        g07 g07Var = new g07(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = g07Var;
        } else {
            ei6.j("media cannot be null.");
            throw null;
        }
    }

    public ul4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new g07(jSONObject);
    }

    public ul4(int i) {
        this.a = (byte) 5;
        this.b = ij7.s1(i).a4;
    }

    public ul4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 4;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public ul4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new ow5(uri, clipDescription, uri2);
        } else {
            this.b = new jp3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public ul4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public /* synthetic */ ul4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
