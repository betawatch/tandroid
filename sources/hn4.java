// default package

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.File;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hn4 implements jn4, m58, lv4, u9, sj6, hpa, je1, df4, kc8, o50, syc, f23, mq9, qo8, rba, x0d, zac, ma9 {
    public final /* synthetic */ byte a;
    public Object b;

    public hn4() {
        this.a = (byte) 14;
        this.b = new LinkedHashMap(0, 0.75f, true);
    }

    public static boolean P0(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    public static String X0(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    @Override // o50
    public final void A() {
        ((az6) this.b).q1 = true;
    }

    @Override // mq9
    public final void A0() {
        vsb vsbVar = (vsb) this.b;
        if (vsbVar.n0 != null) {
            vsbVar.x0(null, true);
        }
        vsbVar.H0.setViewHidden(true);
    }

    @Override // je1
    public final pe1 B() {
        return ((sr8) this.b).W();
    }

    @Override // zac
    public final void B0(int i, long j) {
        ArrayList arrayList;
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null || (arrayList = aqbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((aqb) f29Var.d.T.get(i)).X = j;
    }

    @Override // o50
    public final void C() {
        zc4 zc4Var = ((az6) this.b).b0;
        if (zc4Var != null) {
            zc4Var.a.m0 = true;
        }
    }

    @Override // jn4
    public final boolean C0() {
        return false;
    }

    @Override // zac
    public final void D0(long j) {
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null) {
            return;
        }
        aqbVar.D = j;
        aqbVar.j = true;
        f29Var.w(true);
    }

    @Override // mq9
    public final void E() {
        wb wbVar = ((vsb) this.b).t0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // sj6
    public final void E0(int i, int i2) {
        ((gn9) this.b).q(i, i2);
    }

    @Override // je1
    public final pe1 F() {
        ka6 ka6Var = ((sr8) this.b).D0;
        for (int i = 0; i < ka6Var.getChildCount(); i++) {
            if (ka6Var.getChildAt(i) instanceof pe1) {
                return (pe1) ka6Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // jn4
    public final boolean F0() {
        return !((r07) this.b).p.r();
    }

    @Override // mq9
    public final void G() {
        vsb vsbVar = (vsb) this.b;
        if (vsbVar.G0) {
            vsbVar.G0 = false;
        } else {
            vsbVar.O0.b(1);
            vsbVar.s((v21) v21.a.get(0));
        }
    }

    public final void G0(StringBuilder sb, Iterator it) {
        ix2 ix2Var = (ix2) this.b;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(ix2.b(entry.getKey()));
            sb.append("=");
            sb.append(ix2.b(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) ix2Var.a);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(ix2.b(entry2.getKey()));
                sb.append("=");
                sb.append(ix2.b(entry2.getValue()));
            }
        }
    }

    @Override // zac
    public final void H() {
        f29 f29Var = (f29) this.b;
        f29Var.s(null, null, true);
        qtb qtbVar = ((gtb) f29Var).G0;
        gtb gtbVar = qtbVar.b1;
        if (gtbVar != null) {
            gtbVar.s(null, null, true);
        }
        vsb vsbVar = qtbVar.z1;
        if (vsbVar != null) {
            vsbVar.h0();
        }
        htb htbVar = qtbVar.g1;
        if (htbVar != null) {
            htbVar.setHasRoundVideo(false);
        }
        aqb aqbVar = qtbVar.O1;
        if (aqbVar != null) {
            File file = aqbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                aqbVar = qtbVar.O1;
                aqbVar.o0 = null;
            }
            if (aqbVar.p0 != null) {
                try {
                    new File(qtbVar.O1.p0).delete();
                } catch (Exception unused2) {
                }
                qtbVar.O1.p0 = null;
            }
        }
    }

    public final void H0(long j) {
        HashMap I0 = I0();
        Integer num = (Integer) I0.get(Long.valueOf(j));
        I0.put(Long.valueOf(j), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        W0(I0);
    }

    @Override // zac
    public final void I(boolean z, float f) {
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar != null) {
            aqbVar.Z = f;
            aqbVar.j = true;
            b0d b0dVar = f29Var.e;
            if (b0dVar == null || b0dVar.U() == -9223372036854775807L) {
                return;
            }
            f29Var.m((long) (f * f29Var.e.U()));
        }
    }

    public final HashMap I0() {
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

    public final boolean J0(String str) {
        String O0 = O0(str);
        return "1".equals(O0) || Boolean.parseBoolean(O0);
    }

    @Override // je1
    public final long K() {
        return ((sr8) this.b).getCaptionsVideoPosition();
    }

    @Override // sj6
    public final void K0(int i, int i2) {
        ((gn9) this.b).n(i, i2, null);
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        ((yi6) this.b).f(f);
    }

    public final Integer L0(String str) {
        String O0 = O0(str);
        if (TextUtils.isEmpty(O0)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(O0));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + X0(str) + "(" + O0 + ") into an int");
            return null;
        }
    }

    @Override // zac
    public final void M(float f) {
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null) {
            return;
        }
        aqbVar.s0 = f;
        aqbVar.j = true;
        f29Var.y(true);
    }

    public final JSONArray M0(String str) {
        String O0 = O0(str);
        if (TextUtils.isEmpty(O0)) {
            return null;
        }
        try {
            return new JSONArray(O0);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + X0(str) + ": " + O0 + ", falling back to default");
            return null;
        }
    }

    @Override // qo8
    public final void N(int i, boolean z, boolean z2) {
        fn8 fn8Var = (fn8) this.b;
        fn8Var.removeSelfFromStack();
        if (z) {
            return;
        }
        fn8Var.h0(fn8Var.b, fn8Var.c, z2, i);
    }

    public final String N0(Resources resources, String str, String str2) {
        String[] strArr;
        String O0 = O0(str2);
        if (!TextUtils.isEmpty(O0)) {
            return O0;
        }
        String O02 = O0(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(O02)) {
            return null;
        }
        int identifier = resources.getIdentifier(O02, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", X0(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        JSONArray M0 = M0(str2.concat("_loc_args"));
        if (M0 == null) {
            strArr = null;
        } else {
            int length = M0.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = M0.optString(i);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + X0(str2) + ": " + Arrays.toString(strArr) + " Default value will be used.", e);
            return null;
        }
    }

    @Override // sj6
    public final void O(int i, int i2) {
        ((gn9) this.b).p(i, i2);
    }

    public final String O0(String str) {
        Bundle bundle = (Bundle) this.b;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String replace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(replace)) {
                str = replace;
            }
        }
        return bundle.getString(str);
    }

    @Override // mq9
    public final boolean P() {
        vsb vsbVar = (vsb) this.b;
        boolean z = vsbVar.n0 == null;
        if (!z) {
            vsbVar.x0(null, true);
        }
        return z;
    }

    @Override // zac
    public final void Q(boolean z) {
        f29 f29Var = (f29) this.b;
        if (f29Var.i()) {
            f29Var.I.getClass();
        }
        f29Var.x(-4, z);
    }

    public final void Q0(Exception exc) {
        p pVar = (p) this.b;
        if (pVar.U0) {
            return;
        }
        pVar.V0(true, false);
        pVar.R0(false);
        if ((exc instanceof e1) || (exc instanceof f1)) {
            ek.t0(on6.M0(2131747010, null), pVar);
        } else {
            ek.t0(exc.getMessage(), pVar);
        }
    }

    @Override // zac
    public final void R(float f, int i) {
        ArrayList arrayList;
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null || (arrayList = aqbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((aqb) f29Var.d.T.get(i)).P = f;
    }

    public final void R0() {
        as5 as5Var = (as5) this.b;
        int i = as5Var.L - 1;
        as5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (zs5 zs5Var : as5Var.N) {
            zs5Var.b();
            i2 += zs5Var.c0.a;
        }
        nkc[] nkcVarArr = new nkc[i2];
        int i3 = 0;
        for (zs5 zs5Var2 : as5Var.N) {
            zs5Var2.b();
            int i4 = zs5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                zs5Var2.b();
                nkcVarArr[i3] = zs5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        as5Var.M = new okc(nkcVarArr);
        as5Var.K.r(as5Var);
    }

    @Override // je1
    public final FrameLayout S() {
        return (sr8) this.b;
    }

    public final Bundle S0() {
        Bundle bundle = (Bundle) this.b;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    @Override // o50
    public final void T(ewe eweVar) {
        yk2 yk2Var = ((az6) this.b).e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new f50(yk2Var, eweVar, (byte) 1));
        }
    }

    public final ArrayList T0() {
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

    @Override // je1
    public final long U() {
        return ((sr8) this.b).getCaptionsTrimEnd();
    }

    public final void U0(String str) {
        ArrayList T0 = T0();
        boolean z = false;
        for (int size = T0.size() - 1; size >= 0; size--) {
            if (((String) T0.get(size)).equalsIgnoreCase(str)) {
                T0.remove(size);
                z = true;
            }
        }
        if (z) {
            ((SharedPreferences) this.b).edit().putString("market_search_recent", TextUtils.join("\n", T0)).apply();
        }
    }

    @Override // hpa
    public final void V(ipa ipaVar) {
        as5 as5Var = (as5) this.b;
        as5Var.K.V(as5Var);
    }

    @Override // rba
    public final boolean V0(int i, View view) {
        return false;
    }

    @Override // zac
    public final void W(float f) {
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null) {
            return;
        }
        aqbVar.P = f;
        f29Var.b();
    }

    public final void W0(HashMap hashMap) {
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

    @Override // jn4
    public final ByteBuffer X() {
        r07 r07Var = (r07) this.b;
        r07Var.p.c();
        return (ByteBuffer) r07Var.p.f;
    }

    @Override // lv4
    public final Cursor Y(Uri uri, String[] strArr, String[] strArr2) {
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

    @Override // syc
    public final void Z() {
        ((uv7) this.b).b();
    }

    @Override // rba
    public final void a(float f) {
        ap8 ap8Var = (ap8) this.b;
        zo8[] zo8VarArr = ap8Var.n;
        if (f != 1.0f || zo8VarArr[1].getVisibility() == 0) {
            if (ap8Var.w) {
                zo8VarArr[0].setTranslationX((-f) * r6.getMeasuredWidth());
                zo8VarArr[1].setTranslationX(zo8VarArr[0].getMeasuredWidth() - (f * zo8VarArr[0].getMeasuredWidth()));
            } else {
                zo8VarArr[0].setTranslationX(r6.getMeasuredWidth() * f);
                zo8VarArr[1].setTranslationX((f * zo8VarArr[0].getMeasuredWidth()) - zo8VarArr[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                zo8 zo8Var = zo8VarArr[0];
                zo8VarArr[0] = zo8VarArr[1];
                zo8VarArr[1] = zo8Var;
                zo8Var.setVisibility(8);
            }
        }
    }

    @Override // o50
    public final void a0() {
        ((az6) this.b).u();
    }

    @Override // x0d
    public final void b(b1d b1dVar) {
        Iterator it = ((lv8) this.b).h.iterator();
        while (it.hasNext()) {
            iv8 iv8Var = (iv8) it.next();
            iv8Var.i.execute(new ik8(iv8Var.h, b1dVar, (byte) 16));
        }
    }

    @Override // o50
    public final void b0(Exception exc) {
        v0e.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        yk2 yk2Var = ((az6) this.b).e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new c50(yk2Var, exc, (byte) 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (r2 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0040, code lost:
    
        if (r2 == 3) goto L18;
     */
    @Override // m58
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(Object obj) {
        Integer num = (Integer) obj;
        sp4 sp4Var = (sp4) this.b;
        Handler handler = sp4Var.E0;
        rz3 rz3Var = sp4Var.F0;
        handler.removeCallbacks(rz3Var);
        int intValue = num.intValue();
        if (sp4Var.J0 != null) {
            int i = sp4Var.G0.w;
            Context n = sp4Var.n();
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
                sp4Var.J0.setImageDrawable(drawable);
                if ((i != 0 || intValue != 1) && ((i == 1 && intValue == 2) || (i == 2 && intValue == 1))) {
                    qp4.a(drawable);
                }
                sp4Var.G0.w = intValue;
            }
        }
        int intValue2 = num.intValue();
        TextView textView = sp4Var.K0;
        if (textView != null) {
            textView.setTextColor(intValue2 == 2 ? sp4Var.H0 : sp4Var.I0);
        }
        handler.postDelayed(rz3Var, 2000L);
    }

    @Override // syc
    public final void c(kyc kycVar) {
        uv7 uv7Var = (uv7) this.b;
        uv7Var.e.execute(new dq7(uv7Var, kycVar, (byte) 13));
    }

    @Override // x0d
    public final void c0() {
        Iterator it = ((lv8) this.b).h.iterator();
        while (it.hasNext()) {
            iv8 iv8Var = (iv8) it.next();
            iv8Var.i.execute(new hv8(iv8Var.h, (byte) 1));
        }
    }

    @Override // lv4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override // rba
    public final void d(int i, boolean z) {
        ap8 ap8Var = (ap8) this.b;
        zo8[] zo8VarArr = ap8Var.n;
        if (zo8VarArr[0].e == i) {
            return;
        }
        ap8Var.e = i == ap8Var.h.getFirstTabId();
        zo8 zo8Var = zo8VarArr[1];
        zo8Var.e = i;
        zo8Var.setVisibility(0);
        ap8Var.v0(true);
        ap8Var.w = z;
        t7 t7Var = ap8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(on6.M0(2131745365, null));
        } else {
            t7Var.setSearchFieldHint(on6.M0(2131745368, null));
        }
    }

    @Override // zac
    public final void d0(long j) {
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null) {
            return;
        }
        aqbVar.r0 = j;
        aqbVar.j = true;
        f29Var.y(true);
    }

    @Override // kc8
    public final void d1(float f) {
        rr8 rr8Var = (rr8) this.b;
        jm8.e(rr8Var.a).k("-1", f);
        rr8Var.e.setBrushSize(f);
    }

    @Override // zac
    public final void e0(boolean z) {
        d6a d6aVar;
        qtb qtbVar = ((gtb) ((f29) this.b)).G0;
        vsb vsbVar = qtbVar.z1;
        if (vsbVar != null) {
            d6a d6aVar2 = null;
            if (!z) {
                if (vsbVar.getSelectedEntity() instanceof d6a) {
                    qtbVar.z1.x0(null, true);
                    return;
                }
                return;
            }
            if (vsbVar.getSelectedEntity() instanceof d6a) {
                return;
            }
            dc8 dc8Var = qtbVar.z1.v0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= dc8Var.getChildCount()) {
                    d6aVar = null;
                    break;
                }
                View childAt = dc8Var.getChildAt(i2);
                if (childAt instanceof d6a) {
                    d6aVar = (d6a) childAt;
                    break;
                }
                i2++;
            }
            if (d6aVar != null) {
                vsb vsbVar2 = qtbVar.z1;
                dc8 dc8Var2 = vsbVar2.v0;
                while (true) {
                    if (i >= dc8Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = dc8Var2.getChildAt(i);
                    if (childAt2 instanceof d6a) {
                        d6aVar2 = (d6a) childAt2;
                        break;
                    }
                    i++;
                }
                vsbVar2.x0(d6aVar2, true);
            }
        }
    }

    @Override // qo8
    public final boolean f() {
        return true;
    }

    @Override // zac
    public final void f0(float f, int i) {
        ArrayList arrayList;
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null || (arrayList = aqbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((aqb) f29Var.d.T.get(i)).V = f;
    }

    @Override // syc
    public final void g(int i, int i2) {
        ((uv7) this.b).e.execute(new cu((Object) this, i, i2, (byte) 13));
    }

    @Override // syc
    public final void g0() {
        ((uv7) this.b).e.execute(new vf7(this, (byte) 9));
    }

    @Override // kc8
    public final float get() {
        rr8 rr8Var = (rr8) this.b;
        v21 currentBrush = rr8Var.e.getCurrentBrush();
        int i = rr8Var.a;
        return currentBrush == null ? jm8.e(i).i : jm8.e(i).f("-1", currentBrush.c());
    }

    @Override // jn4
    public final float getBlurAngle() {
        return ((r07) this.b).t;
    }

    @Override // jn4
    public final float getBlurExcludeBlurSize() {
        return ((r07) this.b).s;
    }

    @Override // jn4
    public final PointF getBlurExcludePoint() {
        return ((r07) this.b).r;
    }

    @Override // jn4
    public final float getBlurExcludeSize() {
        return ((r07) this.b).q;
    }

    @Override // jn4
    public final int getBlurType() {
        return ((r07) this.b).n;
    }

    @Override // jn4
    public final float getContrastValue() {
        return y40.B(((r07) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override // jn4
    public final float getEnhanceValue() {
        return ((r07) this.b).a / 100.0f;
    }

    @Override // jn4
    public final float getExposureValue() {
        return ((r07) this.b).c / 100.0f;
    }

    @Override // jn4
    public final float getFadeValue() {
        return ((r07) this.b).g / 100.0f;
    }

    @Override // jn4
    public final float getGrainValue() {
        return (((r07) this.b).m / 100.0f) * 0.04f;
    }

    @Override // jn4
    public final float getHighlightsValue() {
        return y40.A(((r07) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override // jn4
    public final float getSaturationValue() {
        float f = ((r07) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override // jn4
    public final float getShadowsValue() {
        return y40.A(((r07) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override // jn4
    public final float getSharpenValue() {
        return y40.B(((r07) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override // jn4
    public final float getSoftenSkinValue() {
        return ((r07) this.b).b / 100.0f;
    }

    @Override // jn4
    public final int getTintHighlightsColor() {
        return ((r07) this.b).i;
    }

    @Override // jn4
    public final float getTintHighlightsIntensityValue() {
        return ((r07) this.b).i == 0 ? 0.0f : 0.5f;
    }

    @Override // jn4
    public final int getTintShadowsColor() {
        return ((r07) this.b).h;
    }

    @Override // jn4
    public final float getTintShadowsIntensityValue() {
        return ((r07) this.b).h == 0 ? 0.0f : 0.5f;
    }

    @Override // jn4
    public final float getVignetteValue() {
        return ((r07) this.b).l / 100.0f;
    }

    @Override // jn4
    public final float getWarmthValue() {
        return ((r07) this.b).e / 100.0f;
    }

    @Override // o50
    public final void h(int i) {
        iu6 iu6Var;
        az6 az6Var = (az6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (iu6Var = az6Var.g1) != null) {
            iu6Var.d(i);
        }
        yk2 yk2Var = az6Var.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new ce((Object) yk2Var, i, (byte) 5));
        }
    }

    @Override // o50
    public final void h0() {
        ((az6) this.b).o1 = true;
    }

    @Override // syc
    public final void i(long j, boolean z) {
        if (j == 0) {
            ((uv7) this.b).t = true;
        }
        uv7 uv7Var = (uv7) this.b;
        uv7Var.s = j;
        uv7Var.e.execute(new ts2((Object) this, j, z, (byte) 1));
    }

    @Override // zac
    public final void i0(float f) {
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null) {
            return;
        }
        aqbVar.F = f;
        aqbVar.j = true;
        f29Var.w(true);
    }

    @Override // o50
    public final void j(boolean z) {
        yk2 yk2Var = ((az6) this.b).e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new ytc((byte) 3, yk2Var, z));
        }
    }

    @Override // o50
    public final void j0(ewe eweVar) {
        yk2 yk2Var = ((az6) this.b).e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new f50(yk2Var, eweVar, (byte) 0));
        }
    }

    @Override // syc
    public final void k(float f) {
        ((uv7) this.b).e.execute(new iu(this, f, (byte) 3));
    }

    @Override // x0d
    public final void k0(z0d z0dVar) {
        Iterator it = ((lv8) this.b).h.iterator();
        while (it.hasNext()) {
            iv8 iv8Var = (iv8) it.next();
            kyc a = kyc.a(z0dVar, -9223372036854775807L);
            iv8Var.i.execute(new yf8((Object) iv8Var, (Object) iv8Var.h, (Object) a, (byte) 14));
        }
    }

    @Override // o50
    public final void l(long j) {
        az6 az6Var = (az6) this.b;
        az6Var.r1 = true;
        yk2 yk2Var = az6Var.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new ju((Object) yk2Var, j, (byte) 2));
        }
    }

    @Override // zac
    public final void m(int i) {
        zo2 zo2Var = ((f29) this.b).I;
        if (zo2Var != null) {
            ArrayList arrayList = zo2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                yo2 yo2Var = (yo2) obj;
                if (yo2Var.a == i) {
                    yo2Var.b.e(true, 1.0f);
                    zo2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // je1
    public final long m0() {
        return ((sr8) this.b).getCaptionsTrimStart();
    }

    @Override // ma9
    public final void n(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override // je1
    public final void n0(pe1 pe1Var) {
        ((sr8) this.b).U(pe1Var);
    }

    @Override // je1
    public final void o(boolean z) {
        sr8 sr8Var = (sr8) this.b;
        PhotoViewer photoViewer = sr8Var.X1;
        b0d b0dVar = photoViewer.J2;
        if (b0dVar != null) {
            if (z) {
                if (b0dVar.c0()) {
                    sr8Var.W1 = true;
                    photoViewer.m();
                    photoViewer.J2.f0();
                    return;
                }
                return;
            }
            if (sr8Var.W1) {
                sr8Var.W1 = false;
                if (photoViewer.K2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.J2.g0();
            }
        }
    }

    @Override // zac
    public final void o0(float f) {
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null) {
            return;
        }
        aqbVar.E = f;
        aqbVar.j = true;
        f29Var.w(true);
    }

    @Override // x0d
    public final void onFirstFrameRendered() {
        Iterator it = ((lv8) this.b).h.iterator();
        while (it.hasNext()) {
            iv8 iv8Var = (iv8) it.next();
            iv8Var.i.execute(new hv8(iv8Var.h, (byte) 2));
        }
    }

    @Override // zac
    public final void p(float f) {
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null) {
            return;
        }
        aqbVar.u0 = f;
        aqbVar.j = true;
        f29Var.b();
    }

    @Override // mq9
    public final void p0() {
        vsb vsbVar = (vsb) this.b;
        vsbVar.h0.a.a();
        vsbVar.H0.setViewHidden(false);
    }

    @Override // qo8
    public final void q() {
        fn8 fn8Var = (fn8) this.b;
        int size = fn8Var.b.size();
        wb wbVar = fn8Var.W;
        if (size != 0) {
            wbVar.invalidate();
            fn8Var.i0(true);
        } else {
            wbVar.setPivotX(0.0f);
            fn8Var.W.setPivotY(0.0f);
            fn8Var.i0(false);
        }
    }

    @Override // f23
    public final void q0(c23 c23Var) {
        jy7 jy7Var = (jy7) this.b;
        jy7Var.w1 = true;
        String str = c23Var.c;
        jy7Var.G1.setText(str);
        jy7Var.B0(str, c23Var);
        jy7Var.w1 = false;
        cm.g3(new vf7(this, (byte) 14), 300L);
        jy7Var.I1.requestFocus();
        iy7 iy7Var = jy7Var.I1;
        iy7Var.setSelection(iy7Var.length());
    }

    @Override // zac
    public final void r0(float f, int i) {
        ArrayList arrayList;
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null || (arrayList = aqbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((aqb) f29Var.d.T.get(i)).W = f;
    }

    @Override // u9
    public final void s(Object obj) {
        t9 t9Var = (t9) obj;
        dy4 dy4Var = (dy4) this.b;
        zx4 zx4Var = (zx4) dy4Var.F.pollLast();
        if (zx4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = zx4Var.a;
        int i = zx4Var.b;
        ax4 u = dy4Var.c.u(str);
        if (u != null) {
            u.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }

    @Override // o50
    public final void s0() {
        zc4 zc4Var = ((az6) this.b).b0;
        if (zc4Var != null) {
            zc4Var.a();
        }
    }

    @Override // qo8
    public final void t(Editable editable) {
        fn8 fn8Var = (fn8) this.b;
        yz3 yz3Var = fn8Var.S;
        fn8Var.a = editable;
        yz3Var.setText(editable);
    }

    @Override // zac
    public final void t0(float f) {
        aqb aqbVar = ((f29) this.b).d;
        if (aqbVar == null) {
            return;
        }
        aqbVar.a0 = f;
        aqbVar.j = true;
    }

    public final String toString() {
        switch (this.a) {
            case 18:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // je1
    public final FrameLayout u() {
        return ((sr8) this.b).X1.i0;
    }

    @Override // zac
    public final void u0() {
        ((f29) this.b).p(null);
    }

    @Override // zac
    public final void v(float f) {
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null) {
            return;
        }
        aqbVar.G = f;
        aqbVar.j = true;
        f29Var.b();
    }

    @Override // je1
    public final void v0(long j) {
        vc4 vc4Var;
        PhotoViewer photoViewer = ((sr8) this.b).X1;
        b0d b0dVar = photoViewer.J2;
        if (b0dVar == null || (vc4Var = b0dVar.d) == null || !vc4Var.c0()) {
            return;
        }
        photoViewer.J2.o0(j);
    }

    @Override // ma9
    public final void w() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // je1
    public final void w0(ca4 ca4Var) {
        ((sr8) this.b).m0(ca4Var);
    }

    @Override // sj6
    public final void x(int i, int i2) {
        ((gn9) this.b).j(i, i2);
    }

    @Override // o50
    public final void x0(long j, int i, long j2) {
        yk2 yk2Var = ((az6) this.b).e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new e50((Object) yk2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // zac
    public final void y(long j, boolean z) {
        f29 f29Var = (f29) this.b;
        if (!z) {
            f29Var.m(j);
            return;
        }
        b0d b0dVar = f29Var.e;
        if (b0dVar != null) {
            b0dVar.p0(j, true);
            return;
        }
        if (f29Var.i()) {
            f29Var.I.m(j, true);
            return;
        }
        b0d b0dVar2 = f29Var.H;
        if (b0dVar2 != null) {
            b0dVar2.p0(j, false);
        }
    }

    @Override // zac
    public final void y0(float f) {
        f29 f29Var = (f29) this.b;
        aqb aqbVar = f29Var.d;
        if (aqbVar == null) {
            return;
        }
        aqbVar.t0 = f;
        aqbVar.j = true;
        f29Var.y(true);
    }

    @Override // je1
    public final f6c z() {
        return ((sr8) this.b).u1;
    }

    @Override // df4
    public final void z0(float f, int i) {
        ((yi6) this.b).f(f);
    }

    public /* synthetic */ hn4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ hn4(byte b) {
        this.a = b;
    }

    public hn4(Bundle bundle) {
        this.a = (byte) 22;
        this.b = new Bundle(bundle);
    }

    @Override // mq9
    public final void D() {
    }

    @Override // qo8
    public final void J() {
    }

    @Override // rba
    public final void e() {
    }

    @Override // x0d
    public final void l0() {
    }

    public hn4(int i) {
        this.a = (byte) 5;
        this.b = ep7.s1(i).d4;
    }

    public hn4(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 4;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    public hn4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }
}
