// default package

import android.app.Activity;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class m7g implements my8, n59, fc9, nj9, yv2 {
    public static volatile m7g f;
    public static final g18 h = new g18();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public m7g(File file) {
        this.a = (byte) 9;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(S(bufferedReader));
        mk6 mk6Var = (mk6) hashMap.get("content-type");
        String str = mk6Var == null ? null : (String) mk6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            lk6 lk6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (lk6Var != null) {
                        lk6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(lk6Var);
                        mk6 mk6Var2 = (mk6) lk6Var.a.get("content-location");
                        hashMap2.put(mk6Var2 == null ? null : mk6Var2.a, lk6Var);
                    }
                    lk6Var = new lk6();
                    lk6Var.b = (File) this.b;
                    lk6Var.a.putAll(S(bufferedReader));
                    lk6Var.c = jArr[0];
                }
            }
            if (lk6Var != null && lk6Var.c != 0 && lk6Var.d != 0) {
                arrayList.add(lk6Var);
                mk6 mk6Var3 = (mk6) lk6Var.a.get("content-location");
                hashMap2.put(mk6Var3 != null ? mk6Var3.a : null, lk6Var);
            }
        }
        bufferedReader.close();
    }

    public static m7g D(fid fidVar) {
        m7g m7gVar;
        int i;
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(5);
        int i3 = calendar.get(2) + 1;
        int i4 = calendar.get(1);
        calendar.add(5, -1);
        int i5 = calendar.get(5);
        int i6 = calendar.get(2) + 1;
        calendar.get(1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, 1);
        int i7 = calendar2.get(5);
        int i8 = calendar2.get(2) + 1;
        calendar2.get(1);
        m7g m7gVar2 = new m7g(i2 + "_" + i3 + "_" + i4);
        ArrayList<qpb> arrayList = fidVar.contacts;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            qpb qpbVar = arrayList.get(i9);
            i9++;
            qpb qpbVar2 = qpbVar;
            wfb wfbVar = qpbVar2.birthday;
            int i10 = wfbVar.day;
            w8d w8dVar = null;
            ArrayList arrayList2 = (i10 == i2 && wfbVar.month == i3) ? (ArrayList) m7gVar2.d : (i10 == i5 && wfbVar.month == i6) ? (ArrayList) m7gVar2.c : (i10 == i7 && wfbVar.month == i8) ? (ArrayList) m7gVar2.e : null;
            if (arrayList2 != null) {
                int i11 = 0;
                while (true) {
                    if (i11 >= fidVar.users.size()) {
                        m7gVar = m7gVar2;
                        i = i7;
                        break;
                    }
                    m7gVar = m7gVar2;
                    i = i7;
                    if (fidVar.users.get(i11).id == qpbVar2.contact_id) {
                        w8dVar = fidVar.users.get(i11);
                        break;
                    }
                    i11++;
                    i7 = i;
                    m7gVar2 = m7gVar;
                }
                if (w8dVar != null && !hif.D(w8dVar)) {
                    arrayList2.add(w8dVar);
                }
            } else {
                m7gVar = m7gVar2;
                i = i7;
            }
            i7 = i;
            m7gVar2 = m7gVar;
        }
        return m7gVar2;
    }

    public static void m(String str, String str2, HashMap hashMap) {
        mk6 mk6Var = new mk6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    mk6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = sr2.n(1, 1, trim3);
                    }
                    mk6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), mk6Var);
    }

    public final void A(wq7 wq7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                lq7 lq7Var = (lq7) obj;
                IconCompat a = lq7Var.a();
                boolean z = lq7Var.d;
                Bundle bundle2 = lq7Var.a;
                Notification.Action.Builder a2 = hr7.a(a != null ? t0i.a(a, null) : null, lq7Var.h, lq7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    ir7.a(a2, z);
                }
                if (i2 >= 31) {
                    jr7.a(a2, false);
                }
                gr7.a(a2, bundle3);
                na9[] na9VarArr = lq7Var.c;
                if (na9VarArr != null) {
                    for (RemoteInput remoteInput : na9.a(na9VarArr)) {
                        gr7.b(a2, remoteInput);
                    }
                }
                arrayList.add(gr7.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.c;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.d;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = wq7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            wq7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final void B(l7g l7gVar) {
        if (((l7g) this.c) != l7gVar) {
            return;
        }
        j7g j7gVar = (j7g) this.d;
        if (j7gVar != null) {
            pm.r(j7gVar);
            this.d = null;
        }
        j7g j7gVar2 = (j7g) this.e;
        if (j7gVar2 != null) {
            pm.r(j7gVar2);
            this.e = null;
        }
        synchronized (q7g.y) {
            q7g q7gVar = q7g.A;
            if (q7gVar != null) {
                q7gVar.q();
                q7g.A = null;
            }
        }
        this.c = null;
        l7gVar.c.run(-1L);
        d0();
    }

    public final idb E(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            idb idbVar = (idb) arrayList.get(i);
            if (idbVar != null && idbVar.b == i9Var) {
                return idbVar;
            }
        }
        idb idbVar2 = new idb((Context) this.c, i9Var);
        arrayList.add(idbVar2);
        return idbVar2;
    }

    @Override // yv2
    public final boolean E1(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final Boolean F(dsb dsbVar) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G() {
        ArrayList arrayList = (ArrayList) this.b;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    u9f u9fVar = (u9f) arrayList.get(i2);
                    if (u9fVar.b == u9fVar.a.size()) {
                    }
                }
                return true;
            }
            if (((u9f) arrayList.get(i)).b == -1) {
                break;
            }
            i++;
        }
    }

    public final boolean H(n57 n57Var, CharacterStyle characterStyle) {
        return (characterStyle instanceof ClickableSpan) && ((so7) this.d).m(n57Var, (ClickableSpan) characterStyle);
    }

    public final boolean I() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final fv J(x76 x76Var, CharacterStyle characterStyle) {
        fv fvVar = (fv) this.e;
        if (fvVar != null) {
            fvVar.a(true);
            this.e = null;
        }
        if (x76Var == null || characterStyle == null) {
            return null;
        }
        fv fvVar2 = new fv(this, x76Var, characterStyle, (byte) 2);
        this.e = fvVar2;
        return fvVar2;
    }

    @Override // yv2
    public final boolean J1() {
        return false;
    }

    @Override // yv2
    public final boolean K() {
        return false;
    }

    public final fu9 L(uv5 uv5Var) {
        fu9 fu9Var = new fu9(((e) this.b).getContext(), (ave) this.c);
        uv5Var.p = new pm1(fu9Var, (byte) 0);
        return fu9Var;
    }

    public final boolean M(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(E(i9Var), new n37((Context) this.c, (ndb) menuItem));
    }

    @Override // yv2
    public final boolean M0(dsb dsbVar) {
        return false;
    }

    public final boolean N(i9 i9Var, f37 f37Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        idb E = E(i9Var);
        cka ckaVar = (cka) this.e;
        Menu menu = (Menu) ckaVar.get(f37Var);
        if (menu == null) {
            menu = new d47((Context) this.c, f37Var);
            ckaVar.put(f37Var, menu);
        }
        return callback.onCreateActionMode(E, menu);
    }

    @Override // yv2
    public final boolean N0() {
        return true;
    }

    @Override // yv2
    public final uv5 N1(ViewGroup viewGroup) {
        return null;
    }

    public final void O(x76 x76Var, n57 n57Var, ArrayList arrayList, CharacterStyle characterStyle) {
        String url;
        e eVar = (e) this.b;
        if (characterStyle == null || eVar.getParentActivity() == null) {
            return;
        }
        if (characterStyle instanceof cff) {
            w(n57Var, (cff) characterStyle);
            return;
        }
        if (characterStyle instanceof gff) {
            if (H(n57Var, characterStyle)) {
                return;
            }
            P(x76Var, n57Var, arrayList, characterStyle, true);
            return;
        }
        if (characterStyle instanceof zo4) {
            zo4 zo4Var = (zo4) characterStyle;
            m0(x76Var, n57Var, arrayList, zo4Var, zo4Var.b);
            return;
        }
        if (!(characterStyle instanceof dff)) {
            if (!(characterStyle instanceof URLSpan) || (url = ((URLSpan) characterStyle).getURL()) == null) {
                return;
            }
            if (url.startsWith("tel:")) {
                q0(x76Var, characterStyle, url.substring(4));
                return;
            } else {
                n0(x76Var, n57Var, arrayList, characterStyle, url);
                return;
            }
        }
        String url2 = ((dff) characterStyle).getURL();
        if (url2 != null) {
            if (url2.startsWith("tel:")) {
                q0(x76Var, characterStyle, url2.substring(4));
                return;
            }
            if (url2.startsWith("tonaddress:")) {
                r0(x76Var, characterStyle, url2.substring(11));
                return;
            }
            if (url2.startsWith("card:")) {
                k0(x76Var, characterStyle, url2.substring(5));
                return;
            }
            if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                return;
            }
            if (!url2.startsWith("@")) {
                n0(x76Var, n57Var, arrayList, characterStyle, url2);
                return;
            }
            String substring = url2.substring(1);
            fv J = J(x76Var, characterStyle);
            TLObject g2 = s().g2(substring);
            um1 um1Var = new um1(this, J, x76Var, substring, characterStyle, (byte) 8);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(eVar.getCurrentAccount());
            vvd vvdVar = new vvd();
            vvdVar.username = substring;
            J.b = new ns2(connectionsManager, connectionsManager.sendRequest(vvdVar, new yo0((Object) this, (Object) g2, (Object) um1Var, (Object) substring, (Object) connectionsManager, (Object) J, (byte) 4)), (byte) 5);
            J.d();
        }
    }

    public final void P(x76 x76Var, n57 n57Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        e eVar = (e) this.b;
        if (characterStyle == null || eVar.getParentActivity() == null) {
            return;
        }
        if (characterStyle instanceof cff) {
            w(n57Var, (cff) characterStyle);
            return;
        }
        if (characterStyle instanceof gff) {
            w8d b2 = s().b2(Utilities.B(((gff) characterStyle).getURL()));
            if (b2 != null) {
                n();
                s().N3(b2, null, eVar, 0);
                return;
            }
            return;
        }
        if (characterStyle instanceof zo4) {
            zo4 zo4Var = (zo4) characterStyle;
            m0(x76Var, n57Var, arrayList, zo4Var, zo4Var.b);
            return;
        }
        if (!(characterStyle instanceof dff)) {
            if (!(characterStyle instanceof URLSpan)) {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(x76Var);
                    return;
                }
                return;
            }
            String url = ((URLSpan) characterStyle).getURL();
            if (url != null) {
                if (url.startsWith("tel:")) {
                    q0(x76Var, characterStyle, url.substring(4));
                    return;
                }
                if (!url.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                    c0(url, characterStyle, x76Var, i4h.A(url) ? false : !z && (((characterStyle instanceof fff) && !url.startsWith("mailto:")) || pm.I3(url)));
                    return;
                }
                n();
                Activity parentActivity = eVar.getParentActivity();
                if (!url.contains("://")) {
                    url = "https://".concat(url);
                }
                i4h.u(parentActivity, url);
                return;
            }
            return;
        }
        String url2 = ((dff) characterStyle).getURL();
        if (url2 != null) {
            if (url2.startsWith("tel:")) {
                q0(x76Var, characterStyle, url2.substring(4));
                return;
            }
            if (url2.startsWith("tonaddress:")) {
                r0(x76Var, characterStyle, url2.substring(11));
                return;
            }
            if (url2.startsWith("card:")) {
                k0(x76Var, characterStyle, url2.substring(5));
                return;
            }
            if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                return;
            }
            String c = i4h.c(url2);
            if (c == null) {
                if (url2.startsWith("#") || url2.startsWith("$")) {
                    V(new lg5(url2, (ave) this.c));
                    return;
                } else {
                    c0(url2, characterStyle, x76Var, false);
                    return;
                }
            }
            String lowerCase = c.toLowerCase();
            if (!url2.startsWith("@")) {
                c0(url2, characterStyle, x76Var, false);
            } else {
                n();
                s().M3(lowerCase, eVar, 0, J(x76Var, characterStyle));
            }
        }
    }

    @Override // yv2
    public final boolean Q(int i) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0066  */
    @Override // n59
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        float f2;
        float f3;
        b69 b69Var;
        y59 k;
        float f4;
        int i;
        float f5;
        ku1 ku1Var = (ku1) this.b;
        ah0 U6 = ku1Var.U6(((n57) this.c).j1(), true);
        float f6 = 0.0f;
        if (U6 instanceof nb2) {
            b69 b69Var2 = ((nb2) U6).R;
            y59 k2 = b69Var2.k(a69Var);
            if (k2 == null) {
                f5 = 0.0f;
                f3 = f5;
                f2 = f6;
                ku1Var.Hb(U6, (n57) this.c, (o59) this.d, view, f2, f3, a69Var, false, (a69Var == null && a69Var.a) ? true : z, z2, false);
                ((tk8) this.e).b(false);
            }
            f6 = b69Var2.b + k2.w + (k2.z / 2.0f);
            f4 = b69Var2.c + k2.x;
            i = k2.A;
        } else {
            if (!(U6 instanceof pl1) || (k = (b69Var = ((pl1) U6).d0).k(a69Var)) == null) {
                f2 = 0.0f;
                f3 = 0.0f;
                ku1Var.Hb(U6, (n57) this.c, (o59) this.d, view, f2, f3, a69Var, false, (a69Var == null && a69Var.a) ? true : z, z2, false);
                ((tk8) this.e).b(false);
            }
            f6 = b69Var.b + k.w + (k.z / 2.0f);
            f4 = b69Var.c + k.x;
            i = k.A;
        }
        f5 = f4 + (i / 2.0f);
        f3 = f5;
        f2 = f6;
        ku1Var.Hb(U6, (n57) this.c, (o59) this.d, view, f2, f3, a69Var, false, (a69Var == null && a69Var.a) ? true : z, z2, false);
        ((tk8) this.e).b(false);
    }

    public final HashMap S(BufferedReader bufferedReader) {
        String str;
        StringBuilder sb;
        HashMap hashMap = new HashMap();
        loop0: while (true) {
            str = null;
            sb = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break loop0;
                }
                long[] jArr = (long[]) this.e;
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                String trim = readLine.trim();
                if (trim.isEmpty()) {
                    break loop0;
                }
                if (str == null || sb == null) {
                    int indexOf = trim.indexOf(58);
                    if (indexOf >= 0) {
                        String trim2 = trim.substring(0, indexOf).trim();
                        String trim3 = trim.substring(indexOf + 1).trim();
                        if (trim3.endsWith(";")) {
                            sb = vd4.t(trim3);
                            str = trim2;
                        } else {
                            m(trim2, trim3, hashMap);
                        }
                    }
                } else {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                }
            }
            m(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            m(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    public final void V(e eVar) {
        n();
        ((e) this.b).presentFragment(eVar);
    }

    @Override // yv2
    public final void X(a5c a5cVar, boolean z) {
        yq yqVar = (yq) this.e;
        kga kgaVar = (kga) yqVar.d;
        if (a5cVar == null || kgaVar.s.getContext() == null) {
            return;
        }
        k5c k5cVar = new k5c();
        k5cVar.access_hash = a5cVar.access_hash;
        k5cVar.id = a5cVar.id;
        i2b i2bVar = new i2b(kgaVar.s.getContext(), kgaVar.s.k1, k5cVar, null, null, (ave) yqVar.c);
        i2bVar.j0 = true;
        i2bVar.h = true;
        i2bVar.b2 = z;
        i2bVar.show();
    }

    @Override // fc9
    public final void Z() {
        ku1 ku1Var = (ku1) this.b;
        ku1Var.showDialog(new gn8((e) ku1Var, 3, true));
    }

    @Override // yv2
    public final long a() {
        return ((kga) ((yq) this.e).d).s.c1;
    }

    @Override // n59
    public final boolean a0() {
        return true;
    }

    @Override // yv2
    public final boolean b() {
        return false;
    }

    @Override // n59
    public final boolean b0() {
        return false;
    }

    @Override // yv2
    public final n57 b1() {
        return ((nb2) this.d).getMessageObject();
    }

    @Override // yv2
    public final boolean b3() {
        return true;
    }

    public final void c0(String str, CharacterStyle characterStyle, x76 x76Var, boolean z) {
        ute uteVar;
        n();
        if (z || pm.I3(str)) {
            sk.o0((e) this.b, str, true, true, true, (!(characterStyle instanceof fff) || (uteVar = ((fff) characterStyle).a) == null || (uteVar.a & 1024) == 0) ? false : true, J(x76Var, characterStyle), null, (ave) this.c);
        } else {
            i4h.s(((e) this.b).getParentActivity(), Uri.parse(str), true, true, J(x76Var, characterStyle));
        }
    }

    @Override // yv2
    public final boolean c1() {
        return false;
    }

    public final Object clone() {
        switch (this.a) {
            case 13:
                m7g m7gVar = new m7g((byte) 13);
                m7gVar.b = new ArrayList((ArrayList) this.b);
                m7gVar.c = new ArrayList((ArrayList) this.c);
                m7gVar.d = (String) this.d;
                m7gVar.e = (String) this.e;
                return m7gVar;
            default:
                return super.clone();
        }
    }

    @Override // nj9
    public final void d() {
        x17 x17Var = (x17) this.b;
        x17Var.a = (byte) 3;
        ni9 ni9Var = (ni9) this.e;
        ni9Var.k4.remove(x17Var);
        ni9Var.w3.remove((em0) this.c);
        ni9Var.j3.O(true);
        ni9Var.s3.onContentChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void d0() {
        boolean z;
        if (((l7g) this.c) == null) {
            l7g l7gVar = (l7g) ((ArrayDeque) this.b).pollFirst();
            this.c = l7gVar;
            if (l7gVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                j7g j7gVar = new j7g(this, l7gVar, r2);
                this.d = j7gVar;
                pm.i3(j7gVar, 10000L);
                zy8 zy8Var = l7gVar.b;
                String str = zy8Var.b;
                String str2 = zy8Var.f;
                k7g k7gVar = new k7g(this, l7gVar);
                wm3 k = q7g.k(str);
                byte[] f2 = q7g.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = c8g.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        xc4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (q7g.y) {
                            q7g q7gVar = q7g.A;
                            if (q7gVar != null) {
                                q7gVar.q();
                                q7g.A = null;
                            }
                            try {
                                q7g q7gVar2 = new q7g(k, str2, f2);
                                q7g.A = q7gVar2;
                                q7gVar2.x = k7gVar;
                                ht htVar = ht.f;
                                if (htVar != null) {
                                    htVar.d.add(q7gVar2);
                                }
                                q7gVar2.j.execute(new n7g(q7gVar2, b));
                                pm.h3(new n7g(q7gVar2, (byte) 2));
                                r2 = q7g.A.i.getLocalPort();
                            } catch (Exception e) {
                                xc4.g(e, true);
                                q7g q7gVar3 = q7g.A;
                                if (q7gVar3 != null) {
                                    q7gVar3.q();
                                    q7g.A = null;
                                }
                            }
                        }
                    }
                }
                l7gVar.d = r2;
                if (r2 == 0) {
                    B(l7gVar);
                }
            }
        }
    }

    public final void e0(int i, ns9 ns9Var) {
        SparseArray sparseArray = (SparseArray) this.c;
        String str = ojf.a;
        d7i.p("Exactly one SampleExporter can be added for each track type.", !(sparseArray.indexOfKey(i) >= 0));
        sparseArray.put(i, ns9Var);
    }

    @Override // n59
    public final boolean e1() {
        return false;
    }

    @Override // yv2
    public final boolean f() {
        return false;
    }

    @Override // yv2
    public final boolean f0() {
        return false;
    }

    @Override // yv2
    public final boolean f2() {
        return false;
    }

    @Override // nj9
    public final void g(dsb dsbVar) {
        String str = (String) this.d;
        dsbVar.localPath = str;
        ni9 ni9Var = (ni9) this.e;
        sc4.I(ni9Var.q3).h0(str, dsbVar);
        x17 x17Var = (x17) this.b;
        x17Var.h = dsbVar;
        x17Var.a = (byte) 2;
        oic oicVar = ((em0) this.c).b;
        if (oicVar instanceof gjc) {
            ((gjc) oicVar).document_id = dsbVar.id;
        }
        ni9Var.k4.remove(x17Var);
        ni9Var.j3.O(false);
        ni9Var.s3.onContentChanged();
    }

    public int g0() {
        return eve.u0(eve.X5, (ave) this.c);
    }

    @Override // yv2
    public final boolean g1() {
        return false;
    }

    @Override // ny8
    public final Object get() {
        return new uj4((xi4) ((v9) this.b).a, (faa) ((my8) this.c).get(), (uw2) ((v9) this.d).a, (daa) ((my8) this.e).get());
    }

    @Override // nj9
    public final void h(float f2) {
        ((x17) this.b).f = f2;
        ni9 ni9Var = (ni9) this.e;
        View L1 = ni9Var.L1((em0) this.c);
        if (L1 instanceof fg9) {
            fg9 fg9Var = (fg9) L1;
            fg9Var.h(fg9Var.j());
            fg9Var.l();
            fg9Var.m(false);
            fg9Var.requestLayout();
            fg9Var.invalidate();
        }
        ni9Var.s3.onContentChanged();
    }

    public final synchronized void h0(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.b;
        if (countDownLatch == null || ((ArrayList) this.c) == null) {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
        if (((Exception) this.e) == null) {
            this.e = exc;
        }
        countDownLatch.countDown();
    }

    @Override // fc9
    public final void i() {
        pm.i3(new ac9((ku1) this.b, (Activity) this.c, (ave) this.d, (n57) this.e, (byte) 2), 200L);
    }

    public final synchronized void i0(hma hmaVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.b) == null || (arrayList = (ArrayList) this.c) == null) {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
        if (((Socket) this.d) == null) {
            this.d = socket;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                hma hmaVar2 = (hma) obj;
                if (hmaVar2 != hmaVar) {
                    hmaVar2.a(new InterruptedException());
                    hmaVar2.interrupt();
                }
            }
        } else {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
        ((CountDownLatch) this.b).countDown();
    }

    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public final void j0(fu9 fu9Var, uv5 uv5Var, x76 x76Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        Layout layout2;
        ?? r13;
        CharacterStyle s0 = s0(x76Var, characterStyle);
        if (s0 == null) {
            return;
        }
        fu9Var.e(uv5Var);
        int g0 = g0();
        if (x76Var != null && (layout = x76Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(s0);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(s0);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = x76Var.getTotalPaddingLeft() - x76Var.getScrollX();
                float totalPaddingTop = x76Var.getTotalPaddingTop() - x76Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    n76 n76Var = new n76(true);
                    n76Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, n76Var);
                    RectF rectF2 = new RectF();
                    n76Var.computeBounds(rectF2, true);
                    Layout w5 = n57.w5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = w5.getWidth();
                    float f2 = 0.0f;
                    for (int i = 0; i < w5.getLineCount(); i++) {
                        width = Math.min(width, w5.getLineLeft(i));
                        f2 = Math.max(f2, w5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f2 - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    layout2 = w5;
                } else {
                    rectF = null;
                    layout2 = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(g0);
                paint.setPathEffect(new CornerPathEffect(pm.M(5.0f)));
                n76 n76Var2 = new n76(true);
                n76Var2.c = true;
                n76Var2.d(layout2, spanStart, 0.0f);
                layout2.getSelectionPath(spanStart, spanEnd, n76Var2);
                n76Var2.a();
                RectF rectF3 = new RectF();
                n76Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(layout2.getPaint());
                textPaint.set(layout2.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pn.cloneSpans(layout2.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    r13 = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    r13 = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan((int) r13), spanEnd, spannableStringBuilder.length(), 33);
                }
                StaticLayout w52 = spannableString != null ? n57.w5(spannableStringBuilder, textPaint, layout2.getWidth(), 0.0f, r13) : StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, layout2.getWidth())).setAlignment(layout2.getAlignment()).setLineSpacing(x76Var.getLineSpacingExtra(), x76Var.getLineSpacingMultiplier()).setIncludePad(x76Var.getIncludeFontPadding()).setBreakStrategy(x76Var.getBreakStrategy()).setHyphenationFrequency(x76Var.getHyphenationFrequency()).build();
                int[] iArr = new int[2];
                x76Var.getLocationOnScreen(iArr);
                fu9Var.I = new du9(n76Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, w52);
                int M = (int) ((pm.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                fu9Var.I.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f3 = M;
                    float width2 = rectF3.width() + f3;
                    Point point = pm.q;
                    if (width2 > point.x - pm.M(8.0f)) {
                        fu9Var.L -= (rectF3.width() + f3) - (point.x - pm.M(8.0f));
                    }
                    float f4 = i2;
                    if (rectF3.height() + f4 > ((point.y - pm.m) - pm.n) - pm.M(8.0f)) {
                        fu9Var.M -= (rectF3.height() + f4) - (((point.y - pm.m) - pm.n) - pm.M(8.0f));
                    }
                    if (rectF != null) {
                        fu9Var.N = rectF.width() / rectF3.width();
                        fu9Var.O = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        p0(fu9Var);
    }

    public final void k0(x76 x76Var, CharacterStyle characterStyle, String str) {
        fv J = J(x76Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(((e) this.b).getCurrentAccount());
        qhe qheVar = new qhe();
        qheVar.number = str;
        J.b = new ns2(connectionsManager, connectionsManager.sendRequest(qheVar, new wo0((Object) this, (Object) J, (Object) x76Var, (Object) str, (Object) characterStyle, (byte) 12), null, null, 0, s().x3, 1, true), (byte) 2);
        J.d();
    }

    public final void l(lq7 lq7Var) {
        ((ArrayList) this.b).add(lq7Var);
    }

    @Override // yv2
    public final void l0() {
        u6a.B(((yq) this.e).b).v0(((nb2) this.d).getMessageObject(), null, null);
    }

    public final void m0(x76 x76Var, n57 n57Var, ArrayList arrayList, CharacterStyle characterStyle, kdc kdcVar) {
        e eVar = (e) this.b;
        if (kdcVar == null) {
            return;
        }
        ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? n57Var != null ? new ArrayList(Collections.singletonList(n57Var)) : null : arrayList;
        long e = yhf.h(eVar.getCurrentAccount()).e();
        String A = md6.A(kdcVar, System.currentTimeMillis(), Locale.getDefault(), true);
        uv5 L = uv5.L(eVar, x76Var);
        fu9 L2 = L(L);
        L.b(R.drawable.msg_copy, md6.M0(2131745863, null), new mo7(this, L2, A, (byte) 0), false);
        fu9 fu9Var = L2;
        L.b(R.drawable.msg_calendar2, md6.M0(2131745864, null), new h97((Object) this, (Object) L, (Object) n57Var, A, (TLObject) kdcVar, (Object) L2, (byte) 24), false);
        if (arrayList2 != null) {
            String M0 = md6.M0(2131745862, null);
            qn1 qn1Var = new qn1((Object) this, (Object) L, e, (Object) kdcVar, (Object) arrayList2, (Object) fu9Var, (byte) 3);
            fu9Var = fu9Var;
            L.b(R.drawable.msg_notifications, M0, qn1Var, false);
        }
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        j0(fu9Var, L, x76Var, characterStyle, spannableString);
    }

    @Override // yv2
    public final void m2() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add((boc) this.c);
        u6a.B(((yq) this.e).b).v0(((nb2) this.d).getMessageObject(), arrayList, null);
    }

    public final void n0(x76 x76Var, n57 n57Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        ka7 ka7Var;
        boolean z;
        CharacterStyle characterStyle2;
        boolean z2;
        final ka7 ka7Var2;
        final Activity activity;
        e eVar;
        int i;
        SpannableString spannableString;
        x76 x76Var2;
        m7g m7gVar;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        uv5 uv5Var;
        fu9 fu9Var;
        SpannableString spannableString3;
        e eVar2 = (e) this.b;
        Activity parentActivity = eVar2.getParentActivity();
        ka7 ka7Var3 = new ka7(this, n57Var, characterStyle, (byte) 25);
        uv5 L = uv5.L(eVar2, x76Var);
        fu9 L2 = L(L);
        boolean g = i4h.g(Uri.parse(str), false, null);
        boolean V2 = s().V2(str);
        if (!V2 || g) {
            ka7Var = ka7Var3;
            z = false;
        } else {
            ka7Var = ka7Var3;
            z = true;
        }
        boolean z3 = str.startsWith("#") || str.startsWith("$");
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            characterStyle2 = characterStyle;
            z2 = z;
            ka7Var2 = ka7Var;
            activity = parentActivity;
            eVar = eVar2;
            i = R.drawable.msg_openin;
        } else {
            int i2 = (!z || z3) ? R.drawable.msg_openin : R.drawable.menu_website;
            String M0 = md6.M0((!z || z3) ? 2131747349 : 2131747323, null);
            boolean z4 = z3;
            characterStyle2 = characterStyle;
            eVar = eVar2;
            i = R.drawable.msg_openin;
            p97 p97Var = new p97(this, z, z4, ka7Var, parentActivity, str, n57Var, characterStyle2, x76Var, arrayList);
            z2 = z;
            z3 = z4;
            ka7Var2 = ka7Var;
            activity = parentActivity;
            L.b(i2, M0, p97Var, false);
        }
        if ((z2 && !z3) || startsWith) {
            final byte b = 0;
            L.b(i, md6.M0(2131747325, null), new Runnable(this) { // from class: ro7
                public final /* synthetic */ m7g b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            m7g m7gVar2 = this.b;
                            boolean T2 = m7gVar2.s().T2(true);
                            ka7 ka7Var4 = ka7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!T2) {
                                sk.l0(activity2, (ave) m7gVar2.c, str2, true, new pv0((Object) m7gVar2, str2, (Object) ka7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                ka7Var4.run();
                                i4h.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            m7g m7gVar3 = this.b;
                            boolean T22 = m7gVar3.s().T2(false);
                            ka7 ka7Var5 = ka7Var2;
                            String str3 = str;
                            if (!T22) {
                                ave aveVar = (ave) m7gVar3.c;
                                Activity activity3 = activity;
                                sk.l0(activity3, aveVar, str3, false, new p(m7gVar3, str3, ka7Var5, activity3));
                                break;
                            } else {
                                ka7Var5.run();
                                i4h.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        } else if (!startsWith && !z3 && !g && !V2) {
            final byte b2 = 1;
            L.b(R.drawable.menu_website, md6.M0(2131747323, null), new Runnable(this) { // from class: ro7
                public final /* synthetic */ m7g b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            m7g m7gVar2 = this.b;
                            boolean T2 = m7gVar2.s().T2(true);
                            ka7 ka7Var4 = ka7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!T2) {
                                sk.l0(activity2, (ave) m7gVar2.c, str2, true, new pv0((Object) m7gVar2, str2, (Object) ka7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                ka7Var4.run();
                                i4h.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            m7g m7gVar3 = this.b;
                            boolean T22 = m7gVar3.s().T2(false);
                            ka7 ka7Var5 = ka7Var2;
                            String str3 = str;
                            if (!T22) {
                                ave aveVar = (ave) m7gVar3.c;
                                Activity activity3 = activity;
                                sk.l0(activity3, aveVar, str3, false, new p(m7gVar3, str3, ka7Var5, activity3));
                                break;
                            } else {
                                ka7Var5.run();
                                i4h.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        }
        boolean z5 = z3;
        L.b(R.drawable.msg_copy, md6.M0(z3 ? 2131751686 : startsWith ? 2131751684 : 2131751685, null), new xa1((Object) this, startsWith, str, z5, (byte) 4), false);
        FrameLayout o = o() != null ? o() : eVar.getFragmentView() instanceof FrameLayout ? (FrameLayout) eVar.getFragmentView() : null;
        if (!V2 || z5 || startsWith || str.startsWith("tg:") || o == null) {
            spannableString = null;
        } else {
            spannableString = null;
            L.b(R.drawable.outline_saved_24, md6.M0(2131742188, null), new ka7(this, str, o, (byte) 20), false);
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            if (!(characterStyle2 instanceof fff)) {
                x76Var2 = x76Var;
                m7gVar = this;
                spannableString2 = spannableString;
                characterStyle3 = characterStyle2;
                uv5Var = L;
                fu9Var = L2;
                m7gVar.j0(fu9Var, uv5Var, x76Var2, characterStyle3, spannableString2);
            }
            String d = i4h.d(((fff) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, jq7.h3).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        }
        x76Var2 = x76Var;
        m7gVar = this;
        characterStyle3 = characterStyle2;
        uv5Var = L;
        fu9Var = L2;
        spannableString2 = spannableString3;
        m7gVar.j0(fu9Var, uv5Var, x76Var2, characterStyle3, spannableString2);
    }

    public FrameLayout o() {
        return null;
    }

    public final d41 p() {
        FrameLayout o = o();
        return o != null ? new d41(o, (ave) this.c) : d41.b0((e) this.b);
    }

    public void p0(fu9 fu9Var) {
        ((e) this.b).showDialog(fu9Var);
    }

    public final boolean q(long j) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((w8d) obj).id == j) {
                return true;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.d;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            if (((w8d) obj2).id == j) {
                return true;
            }
        }
        ArrayList arrayList3 = (ArrayList) this.e;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            if (((w8d) obj3).id == j) {
                return true;
            }
        }
        return false;
    }

    public final void q0(x76 x76Var, CharacterStyle characterStyle, String str) {
        fv J = J(x76Var, characterStyle);
        e eVar = (e) this.b;
        wu2 r = wu2.r(eVar.getCurrentAccount());
        ppb ppbVar = (ppb) r.o0.get(x98.i(str, false));
        s75 s75Var = new s75(this, x76Var, str, ppbVar, r, characterStyle, (byte) 4);
        if (ppbVar != null) {
            w8d b2 = s().b2(Long.valueOf(ppbVar.user_id));
            if (b2 != null) {
                s75Var.a(b2);
                return;
            } else {
                eVar.getMessagesStorage().a.b(new ka7(this, ppbVar, s75Var, (byte) 21));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(eVar.getCurrentAccount());
        r5e r5eVar = new r5e();
        r5eVar.phone = x98.i(str, false);
        J.b = new ns2(connectionsManager, connectionsManager.sendRequest(r5eVar, new y95(this, J, s75Var, (byte) 27)), (byte) 4);
        J.d();
    }

    @Override // yv2
    public final bfc r() {
        return (bfc) this.b;
    }

    public final void r0(x76 x76Var, CharacterStyle characterStyle, String str) {
        c F = c.F(((e) this.b).getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        w8d[] w8dVarArr = new w8d[1];
        d6a d6aVar = new d6a(this, x76Var, isValidAddress, str, w8dVarArr, characterStyle);
        if (!isValidAddress) {
            d6aVar.run();
            return;
        }
        fv J = J(x76Var, characterStyle);
        boolean[] zArr = {false};
        if (J != null) {
            J.b = new tm1(zArr, (byte) 7);
            J.d();
        }
        F.q0(new um1(this, zArr, J, w8dVarArr, d6aVar, (byte) 7), str);
    }

    public final rd7 s() {
        return rd7.w1(((e) this.b).getCurrentAccount());
    }

    @Override // yv2
    public final boolean t() {
        return false;
    }

    @Override // yv2
    public final boolean t0(dsb dsbVar) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((ya3) this.e).toString();
            default:
                return super.toString();
        }
    }

    @Override // yv2
    public final boc u() {
        return (boc) this.c;
    }

    public final void w(n57 n57Var, cff cffVar) {
        if (n57Var != null) {
            a9c a9cVar = n57Var.k;
            if (a9cVar != null && a9cVar.noforwards) {
                return;
            }
            rd7 s = s();
            if (s.q2(s.O0(Long.valueOf(-n57.E0(n57Var.k))))) {
                return;
            }
        }
        cffVar.a();
        p().i(md6.M0(2131743545, null)).j();
    }

    @Override // yv2
    public final String w1(boolean z) {
        return null;
    }

    @Override // fc9
    public final void x() {
        pm.i3(new rm1((ku1) this.b, (n57) this.e, (byte) 8), 200L);
    }

    @Override // yv2
    public final boolean y() {
        return true;
    }

    public final void z(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, pm.M(14.66f));
        RectF rectF = pm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, pm.M(14.66f));
        canvas.saveLayerAlpha(rectF, jq7.d4, 31);
        if (md6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - pm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            gg3 gg3Var = (gg3) arrayList.get(i2);
            M = qm8.C(4.0f, gg3Var.g, M);
            if (M < 0) {
                break;
            }
            if (md6.a0) {
                canvas.translate(-gg3Var.g, 0.0f);
                gg3Var.a(canvas);
                canvas.translate(-pm.M(4.0f), 0.0f);
            } else {
                gg3Var.a(canvas);
                canvas.translate(pm.M(4.0f) + gg3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            gg3 gg3Var2 = (gg3) this.e;
            if (gg3Var2 == null || gg3Var2.a != size) {
                fg3 fg3Var = (fg3) this.b;
                gg3 gg3Var3 = new gg3();
                gg3Var3.a = size;
                tre treVar = new tre(dja.j(size, "+"), 10.0f, pm.o());
                treVar.q(fg3Var);
                gg3Var3.c = treVar;
                int M2 = pm.M(9.32f);
                tre treVar2 = gg3Var3.c;
                gg3Var3.g = M2 + ((int) treVar2.c);
                treVar2.h();
                int i3 = eve.h8;
                gg3Var3.f = i3;
                gg3Var3.e = true;
                gg3Var3.d = eve.v0(null, i3, false);
                this.e = gg3Var3;
                gg3Var2 = gg3Var3;
            }
            if (md6.a0) {
                canvas.translate(-gg3Var2.g, 0.0f);
                ((gg3) this.e).a(canvas);
                canvas.translate(-pm.M(4.0f), 0.0f);
            } else {
                gg3Var2.a(canvas);
                canvas.translate(pm.M(4.0f) + ((gg3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // yv2
    public final void C2() {
    }

    @Override // n59
    public final void D0() {
    }

    public void n() {
    }

    @Override // yv2
    public final void o0() {
    }

    @Override // yv2
    public final void C(dsb dsbVar) {
    }

    @Override // yv2
    public final void R2(String str) {
    }

    @Override // yv2
    public final void S1(o6a o6aVar) {
    }

    @Override // yv2
    public final void T(dsb dsbVar) {
    }

    @Override // yv2
    public final void V0(String str) {
    }

    @Override // yv2
    public final void W(dsb dsbVar) {
    }

    @Override // yv2
    public final void Y(String str) {
    }

    @Override // nj9
    public final void e(TLRPC.Photo photo) {
    }

    @Override // nj9
    public final void j(dsb dsbVar) {
    }

    @Override // nj9
    public final void k(dsb dsbVar) {
    }

    @Override // yv2
    public final void n2(dsb dsbVar) {
    }

    @Override // yv2
    public final void v(dsb dsbVar) {
    }

    @Override // yv2
    public final void y2(dsb dsbVar) {
    }

    @Override // yv2
    public final void Z1(Object obj, Object obj2) {
    }

    @Override // nj9
    public final void c(int i, int i2) {
    }

    @Override // yv2
    public final void m1(uzc uzcVar, String str) {
    }

    public CharacterStyle s0(x76 x76Var, CharacterStyle characterStyle) {
        return characterStyle;
    }

    @Override // yv2
    public final void l2(CharSequence charSequence, String str, aw1 aw1Var) {
    }

    public /* synthetic */ m7g(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ m7g(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ m7g(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ m7g(byte b, boolean z) {
        this.a = b;
    }

    public m7g(fg3 fg3Var) {
        this.a = (byte) 5;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = fg3Var;
    }

    public m7g(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 13:
                this.b = new ArrayList();
                this.c = new ArrayList();
                break;
            default:
                this.b = new ArrayDeque();
                break;
        }
    }

    public m7g(Typeface typeface, xg7 xg7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = (byte) 11;
        this.e = typeface;
        this.b = xg7Var;
        this.d = new zg7(1024);
        int a = xg7Var.a(6);
        if (a != 0) {
            int i5 = a + xg7Var.a;
            i = xg7Var.b.getInt(xg7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i << 1];
        int a2 = xg7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + xg7Var.a;
            i2 = xg7Var.b.getInt(xg7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            iy3 iy3Var = new iy3(this, i7);
            wg7 b = iy3Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.c, i7 << 1);
            wg7 b2 = iy3Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                zg7 zg7Var = (zg7) this.d;
                wg7 b3 = iy3Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i9 = a5 + b3.a;
                    i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                zg7Var.a(iy3Var, 0, i4 - 1);
            } else {
                ld6.l("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public m7g(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = hjh.b;
        if (context == null) {
            this.e = k10.f;
        }
    }

    public m7g(Context context, ActionMode.Callback callback) {
        this.a = (byte) 20;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new cka(0);
    }

    public m7g(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new cu(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        i18 i18Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            i18 i18Var2 = (i18) arrayList.get(i2);
            int i3 = i18Var2.e;
            if (i3 > i) {
                i18Var = i18Var2;
                i = i3;
            }
        }
        this.e = i18Var;
    }

    public m7g(String str) {
        this.a = (byte) 3;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = str;
    }

    public m7g(ny0 ny0Var) {
        this.a = (byte) 22;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.b = new WeakReference(ny0Var);
    }

    @Override // yv2
    public final void Q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    public m7g(vq2 vq2Var) {
        this.a = (byte) 21;
        this.b = new ArrayList();
        for (int i = 0; i < vq2Var.b.size(); i++) {
            ((ArrayList) this.b).add(new u9f());
        }
        this.c = new SparseArray();
        this.d = new SparseBooleanArray();
        this.e = new SparseIntArray();
    }

    @Override // yv2
    public final void U(dsb dsbVar, String str, Object obj, boolean z, int i, int i2) {
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
