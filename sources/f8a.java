// default package

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Inflater;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f8a implements yv2, pt4, gq7, mcb, fc9, n59, ny8 {
    public static f8a e;
    public static final String[] f = {"Connection", "Upgrade"};
    public static final String[] h = {"Upgrade", "websocket"};
    public static final String[] n = {"Sec-WebSocket-Version", "13"};
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public f8a(byte b) {
        switch (b) {
            case 3:
                Random random = new Random();
                this.c = new HashMap();
                this.d = random;
                this.a = new HashMap();
                this.b = new HashMap();
                break;
            case 7:
                this.a = new ArrayList();
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 11:
                this.a = new xi7(0);
                this.c = new HashSet();
                long currentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.d = new yi7(currentTimeMillis, currentTimeMillis);
                break;
            case 15:
                this.a = new r18();
                this.b = new r18();
                this.c = new w98();
                break;
            default:
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = new ArrayDeque();
                break;
        }
    }

    public static synchronized f8a H() {
        f8a f8aVar;
        synchronized (f8a.class) {
            f8aVar = e;
            if (f8aVar == null) {
                f8aVar = new f8a((byte) 0);
                e = f8aVar;
            }
        }
        return f8aVar;
    }

    public static boolean d0() {
        return rd7.g1().getBoolean("voice_field_save_text", true);
    }

    public static void q0(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public final ArrayList A() {
        ArrayList arrayList = new ArrayList();
        for (hr4 hr4Var : ((HashMap) this.b).values()) {
            if (hr4Var != null) {
                arrayList.add(hr4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList B() {
        ArrayList arrayList = new ArrayList();
        for (hr4 hr4Var : ((HashMap) this.b).values()) {
            if (hr4Var != null) {
                arrayList.add(hr4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final float D() {
        n7 n7Var = ((twf) this.d).e0;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final boolean E(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.b;
        int[] iArr2 = (int[]) this.a;
        twf twfVar = (twf) this.d;
        if (twfVar.R != null) {
            ChatActivityEnterView chatActivityEnterView = twfVar.b.a;
            gla glaVar = chatActivityEnterView.e2;
            RectF rectF2 = chatActivityEnterView.J4;
            if (glaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                glaVar.getLocationInWindow(iArr4);
                float f2 = iArr3[0] - iArr4[0];
                float f3 = iArr3[1] - iArr4[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > pm.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - pm.M(64.0f);
                    if (chatActivityEnterView.G2 != null && !rectF2.isEmpty() && chatActivityEnterView.G2.getVisibility() == 0) {
                        chatActivityEnterView.G2.getLocationInWindow(new int[2]);
                        width = ((r6[0] - iArr4[0]) + rectF2.left) - pm.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= pm.M(80.0f)) {
                        return false;
                    }
                }
                twfVar.R.getLocationInWindow(iArr2);
                ((ViewGroup) this.c).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    @Override // yv2
    public final boolean E1(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final Boolean F(dsb dsbVar) {
        return null;
    }

    public final List G() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
    }

    public final float I() {
        ku1 ku1Var = ((twf) this.d).b.a.H3;
        if (ku1Var == null) {
            return 0.0f;
        }
        if (ku1Var.a9 != null) {
            return ku1Var.k9 * 0.2f;
        }
        return ku1Var.g9 * (ku1Var.i9 != null ? ku1Var.j9 : 1.0f);
    }

    public final float J() {
        hx1 hx1Var = ((twf) this.d).b.a.I0;
        return hx1Var != null ? hx1Var.getTextSize() : pm.M(18.0f);
    }

    @Override // yv2
    public final boolean J1() {
        return false;
    }

    @Override // yv2
    public final boolean K() {
        return false;
    }

    public final boolean L(Context context) {
        if (((Boolean) this.c) == null) {
            this.c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.b).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final boolean M() {
        ku1 ku1Var = ((twf) this.d).b.a.H3;
        return ku1Var == null || !ku1Var.B();
    }

    @Override // yv2
    public final boolean M0(dsb dsbVar) {
        return false;
    }

    public final boolean N() {
        return DictationAsr.Z() && DictationAsr.b0().length > 0;
    }

    @Override // yv2
    public final boolean N0() {
        return true;
    }

    @Override // yv2
    public final uv5 N1(ViewGroup viewGroup) {
        return null;
    }

    public final boolean O(Context context) {
        Boolean bool = (Boolean) this.b;
        if (bool == null) {
            bool = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.b = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.b).booleanValue();
    }

    public final void P(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = i7g.D0.matcher(trim);
            int i2 = 0;
            while (true) {
                if (!matcher.find()) {
                    break;
                }
                if (matcher.group(0).indexOf(48) == 40) {
                    i2++;
                } else {
                    i2--;
                    if (i2 == 0) {
                        P(i, trim.substring(1, matcher.start()), hashMap);
                        trim = trim.substring(matcher.end()).trim();
                        if (TextUtils.isEmpty(trim)) {
                            return;
                        }
                    }
                }
            }
            if (i2 != 0) {
                throw new Exception(b50.i("Premature end of parens in ", trim));
            }
        }
        int i3 = 0;
        while (true) {
            String[] strArr = (String[]) this.d;
            if (i3 < strArr.length) {
                String str2 = strArr[i3];
                Locale locale = Locale.US;
                Matcher matcher2 = Pattern.compile("(?x)([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\[([^\\]]+?)\\])?\\s*" + Pattern.quote(str2) + "(.*)$").matcher(trim);
                if (matcher2.find()) {
                    P(i - 1, matcher2.group(3), hashMap);
                    String group = matcher2.group(2);
                    if (TextUtils.isEmpty(group)) {
                        hashMap.put(matcher2.group(1), "");
                        return;
                    } else {
                        P(i, group, hashMap);
                        return;
                    }
                }
                i3++;
            } else {
                try {
                    Integer.parseInt(trim);
                    return;
                } catch (Exception unused) {
                    Locale locale2 = Locale.US;
                    if (Pattern.compile("(?!if|return|true|false)([a-zA-Z_$][a-zA-Z_$0-9]*)$").matcher(trim).find()) {
                        return;
                    }
                    if (trim.charAt(0) == '\"' && trim.charAt(trim.length() - 1) == '\"') {
                        return;
                    }
                    try {
                        y8i.c(trim).toString();
                        return;
                    } catch (Exception unused2) {
                        Locale locale3 = Locale.US;
                        Matcher matcher3 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                        if (matcher3.find()) {
                            matcher3.group(1);
                            P(i - 1, matcher3.group(2), hashMap);
                            return;
                        }
                        Matcher matcher4 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\.([^(]+)|\\[([^]]+)\\])\\s*(?:\\(+([^()]*)\\))?$").matcher(trim);
                        if (matcher4.find()) {
                            String group2 = matcher4.group(1);
                            String group3 = matcher4.group(2);
                            String group4 = matcher4.group(3);
                            if (TextUtils.isEmpty(group3)) {
                                group3 = group4;
                            }
                            group3.replace("\"", "");
                            String group5 = matcher4.group(4);
                            if (hashMap.get(group2) == null) {
                                ArrayList arrayList = (ArrayList) this.b;
                                Matcher matcher5 = Pattern.compile("(?:var\\s+)?" + Pattern.quote(group2) + "\\s*=\\s*\\{\\s*(((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+')\\s*:\\s*function\\(.*?\\)\\s*\\{.*?\\}(?:,\\s*)?)*)\\}\\s*;").matcher((String) this.a);
                                String str3 = null;
                                while (true) {
                                    if (!matcher5.find()) {
                                        break;
                                    }
                                    String group6 = matcher5.group();
                                    String group7 = matcher5.group(2);
                                    if (TextUtils.isEmpty(group7)) {
                                        str3 = group7;
                                    } else {
                                        if (!arrayList.contains(group6)) {
                                            arrayList.add(matcher5.group());
                                        }
                                        str3 = group7;
                                    }
                                }
                                Matcher matcher6 = Pattern.compile("((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+'))\\s*:\\s*function\\(([a-z,]+)\\)\\{([^}]+)\\}").matcher(str3);
                                while (matcher6.find()) {
                                    l(matcher6.group(3), matcher6.group(2).split(","));
                                }
                            }
                            if (group5 != null) {
                                if (trim.charAt(trim.length() - 1) != ')') {
                                    throw new Exception("last char not ')'");
                                }
                                if (group5.length() != 0) {
                                    for (String str4 : group5.split(",")) {
                                        P(i, str4, hashMap);
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        Matcher matcher7 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                        if (matcher7.find()) {
                            hashMap.get(matcher7.group(1));
                            P(i - 1, matcher7.group(2), hashMap);
                            return;
                        }
                        int i4 = 0;
                        while (true) {
                            String[] strArr2 = (String[]) this.c;
                            if (i4 >= strArr2.length) {
                                Locale locale4 = Locale.US;
                                Matcher matcher8 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                if (matcher8.find()) {
                                    q(matcher8.group(1));
                                }
                                throw new Exception("Unsupported JS expression ".concat(trim));
                            }
                            String str5 = strArr2[i4];
                            Locale locale5 = Locale.US;
                            Matcher matcher9 = Pattern.compile("(.+?)" + Pattern.quote(str5) + "(.+)").matcher(trim);
                            if (matcher9.find()) {
                                boolean[] zArr = new boolean[1];
                                int i5 = i - 1;
                                V(matcher9.group(1), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(tm6.q("Premature left-side return of ", str5, " in ", trim));
                                }
                                V(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(tm6.q("Premature right-side return of ", str5, " in ", trim));
                                }
                            }
                            i4++;
                        }
                    }
                }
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
        ku1 ku1Var = (ku1) this.a;
        ah0 U6 = ku1Var.U6(((n57) this.b).j1(), true);
        float f6 = 0.0f;
        if (U6 instanceof nb2) {
            b69 b69Var2 = ((nb2) U6).R;
            y59 k2 = b69Var2.k(a69Var);
            if (k2 == null) {
                f5 = 0.0f;
                f3 = f5;
                f2 = f6;
                ku1Var.Hb(U6, (n57) this.b, (o59) this.c, view, f2, f3, a69Var, false, (a69Var == null && a69Var.a) ? true : z, z2, false);
                ((p0f) this.d).b(false);
            }
            f6 = b69Var2.b + k2.w + (k2.z / 2.0f);
            f4 = b69Var2.c + k2.x;
            i = k2.A;
        } else {
            if (!(U6 instanceof pl1) || (k = (b69Var = ((pl1) U6).d0).k(a69Var)) == null) {
                f2 = 0.0f;
                f3 = 0.0f;
                ku1Var.Hb(U6, (n57) this.b, (o59) this.c, view, f2, f3, a69Var, false, (a69Var == null && a69Var.a) ? true : z, z2, false);
                ((p0f) this.d).b(false);
            }
            f6 = b69Var.b + k.w + (k.z / 2.0f);
            f4 = b69Var.c + k.x;
            i = k.A;
        }
        f5 = f4 + (i / 2.0f);
        f3 = f5;
        f2 = f6;
        ku1Var.Hb(U6, (n57) this.b, (o59) this.c, view, f2, f3, a69Var, false, (a69Var == null && a69Var.a) ? true : z, z2, false);
        ((p0f) this.d).b(false);
    }

    @Override // mcb
    public final void S(byte[] bArr, int i, int i2, lcb lcbVar, ct2 ct2Var) {
        s33 s33Var;
        int i3;
        int i4;
        int i5;
        int D;
        w98 w98Var = (w98) this.c;
        int[] iArr = w98Var.b;
        r18 r18Var = w98Var.a;
        r18 r18Var2 = (r18) this.b;
        r18 r18Var3 = (r18) this.a;
        r18Var3.L(i + i2, bArr);
        r18Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (ojf.V(r18Var3, r18Var2, inflater)) {
            r18Var3.L(r18Var2.c, r18Var2.a);
        }
        int i6 = 0;
        w98Var.d = 0;
        w98Var.e = 0;
        w98Var.f = 0;
        w98Var.g = 0;
        w98Var.h = 0;
        w98Var.i = 0;
        r18Var.K(0);
        w98Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (r18Var3.a() >= 3) {
            int i7 = r18Var3.c;
            int A = r18Var3.A();
            int H = r18Var3.H();
            int i8 = r18Var3.b + H;
            if (i8 > i7) {
                r18Var3.N(i7);
                i3 = i6;
                s33Var = null;
            } else {
                char c = 128;
                if (A != 128) {
                    switch (A) {
                        case 20:
                            if (H % 5 == 2) {
                                r18Var3.O(2);
                                Arrays.fill(iArr, i6);
                                int i9 = H / 5;
                                int i10 = i6;
                                while (i10 < i9) {
                                    int A2 = r18Var3.A();
                                    char c2 = c;
                                    double A3 = r18Var3.A();
                                    double A4 = r18Var3.A() - 128;
                                    double A5 = r18Var3.A() - 128;
                                    iArr[A2] = (r18Var3.A() << 24) | (ojf.j((int) ((1.402d * A4) + A3), 0, jq7.d4) << 16) | (ojf.j((int) ((A3 - (0.34414d * A5)) - (A4 * 0.71414d)), 0, jq7.d4) << 8) | ojf.j((int) ((A5 * 1.772d) + A3), 0, jq7.d4);
                                    i10++;
                                    c = c2;
                                    w98Var = w98Var;
                                }
                                w98Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                r18Var3.O(3);
                                int i11 = H - 4;
                                if (((r18Var3.A() & 128) != 0 ? 1 : i6) != 0) {
                                    if (i11 >= 7 && (D = r18Var3.D()) >= 4) {
                                        w98Var.h = r18Var3.H();
                                        w98Var.i = r18Var3.H();
                                        r18Var.K(D - 4);
                                        i11 = H - 11;
                                    }
                                }
                                int i12 = r18Var.b;
                                int i13 = r18Var.c;
                                if (i12 < i13 && i11 > 0) {
                                    int min = Math.min(i11, i13 - i12);
                                    r18Var3.k(i12, min, r18Var.a);
                                    r18Var.N(i12 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                w98Var.d = r18Var3.H();
                                w98Var.e = r18Var3.H();
                                r18Var3.O(11);
                                w98Var.f = r18Var3.H();
                                w98Var.g = r18Var3.H();
                                break;
                            }
                            break;
                    }
                    s33Var = null;
                    i3 = 0;
                } else {
                    if (w98Var.d == 0 || w98Var.e == 0 || w98Var.h == 0 || w98Var.i == 0 || (i4 = r18Var.c) == 0 || r18Var.b != i4 || !w98Var.c) {
                        s33Var = null;
                    } else {
                        r18Var.N(0);
                        int i14 = w98Var.h * w98Var.i;
                        int[] iArr2 = new int[i14];
                        int i15 = 0;
                        while (i15 < i14) {
                            int A6 = r18Var.A();
                            if (A6 != 0) {
                                i5 = i15 + 1;
                                iArr2[i15] = iArr[A6];
                            } else {
                                int A7 = r18Var.A();
                                if (A7 != 0) {
                                    i5 = ((A7 & 64) == 0 ? A7 & 63 : ((A7 & 63) << 8) | r18Var.A()) + i15;
                                    Arrays.fill(iArr2, i15, i5, (A7 & 128) == 0 ? iArr[0] : iArr[r18Var.A()]);
                                }
                            }
                            i15 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, w98Var.h, w98Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = w98Var.f;
                        float f3 = w98Var.d;
                        float f4 = f2 / f3;
                        float f5 = w98Var.g;
                        float f6 = w98Var.e;
                        s33Var = new s33(null, null, null, createBitmap, f5 / f6, 0, 0, f4, 0, TLObject.FLAG_31, -3.4028235E38f, w98Var.h / f3, w98Var.i / f6, false, -16777216, TLObject.FLAG_31, 0.0f, 0);
                    }
                    i3 = 0;
                    w98Var.d = 0;
                    w98Var.e = 0;
                    w98Var.f = 0;
                    w98Var.g = 0;
                    w98Var.h = 0;
                    w98Var.i = 0;
                    r18Var.K(0);
                    w98Var.c = false;
                }
                r18Var3.N(i8);
            }
            if (s33Var != null) {
                arrayList.add(s33Var);
            }
            i6 = i3;
        }
        ct2Var.accept(new v33(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final void V(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i < 0) {
            throw new Exception("recursion limit reached");
        }
        zArr[0] = false;
        String trim = str.trim();
        Matcher matcher = i7g.B0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = i7g.C0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        P(i, trim, hashMap);
    }

    @Override // yv2
    public final void X(a5c a5cVar, boolean z) {
        ku1 ku1Var = ((wt1) this.d).a;
        if (a5cVar == null || ku1Var.getParentActivity() == null) {
            return;
        }
        k5c k5cVar = new k5c();
        k5cVar.access_hash = a5cVar.access_hash;
        k5cVar.id = a5cVar.id;
        i2b i2bVar = new i2b(ku1Var.getParentActivity(), ku1Var, k5cVar, null, ku1Var.e0, ku1Var.Na);
        boolean g8 = ku1Var.g8();
        i2bVar.j0 = g8;
        i2bVar.h = g8;
        i2bVar.b2 = z;
        ku1Var.showDialog(i2bVar);
    }

    @Override // fc9
    public final void Z() {
        e eVar = (e) this.a;
        eVar.showDialog(new gn8(eVar, 3, true));
    }

    @Override // yv2
    public final long a() {
        return ((wt1) this.d).a.q6;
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
        return ((nb2) this.c).getMessageObject();
    }

    @Override // yv2
    public final boolean b3() {
        return true;
    }

    @Override // gq7
    public final void c() {
        rk7 rk7Var = (rk7) this.c;
        if (((fq7) this.b) == null) {
            return;
        }
        f8a f8aVar = (f8a) this.d;
        if (f8aVar != null) {
            f8aVar.c();
            this.d = null;
        }
        int i = rk7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            jq7 jq7Var = (jq7) this.a;
            fq7 fq7Var = (fq7) this.b;
            if (i2 < 0 || i2 >= rk7Var.b) {
                ld6.h(rk7Var.b - 1, dja.m(i2, "Index ", " must be in 0.."));
                return;
            }
            jq7Var.n(fq7Var, rk7Var.a[i2]);
        }
        rk7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final boolean c0() {
        ku1 ku1Var = ((twf) this.d).b.a.H3;
        if (ku1Var == null) {
            return false;
        }
        if (ku1Var.p9 != null) {
            return true;
        }
        Dialog visibleDialog = ku1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    @Override // yv2
    public final boolean c1() {
        return false;
    }

    public final f8a d(int i) {
        if (((fq7) this.b) == null) {
            return this;
        }
        rk7 rk7Var = (rk7) this.c;
        int i2 = rk7Var.b + 1;
        int[] iArr = rk7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            rk7Var.a = iArr;
        }
        int i3 = rk7Var.b;
        iArr[i3] = i;
        rk7Var.b = i3 + 1;
        ((jq7) this.a).a((fq7) this.b, i);
        return this;
    }

    public final void e(sp4 sp4Var) {
        if (((ArrayList) this.a).contains(sp4Var)) {
            zi4.g(sp4Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.a)) {
            ((ArrayList) this.a).add(sp4Var);
        }
        sp4Var.w = true;
    }

    public final void e0(hr4 hr4Var) {
        sp4 sp4Var = hr4Var.c;
        String str = sp4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(sp4Var.e, hr4Var);
        if (uq4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + sp4Var);
        }
    }

    @Override // n59
    public final boolean e1() {
        return false;
    }

    @Override // yv2
    public final boolean f() {
        return ((wt1) this.d).a.k4 == 1;
    }

    @Override // yv2
    public final boolean f0() {
        return false;
    }

    @Override // yv2
    public final boolean f2() {
        return false;
    }

    public final f8a g(int i) {
        if (((fq7) this.b) == null) {
            return this;
        }
        f8a f8aVar = (f8a) this.d;
        if (f8aVar == null) {
            f8aVar = new f8a(jq7.e(), (fq7) this.b);
            this.d = f8aVar;
        }
        f8aVar.d(i);
        return this;
    }

    public final void g0(hr4 hr4Var) {
        HashMap hashMap = (HashMap) this.b;
        sp4 sp4Var = hr4Var.c;
        if (sp4Var.W) {
            ((xq4) this.d).f(sp4Var);
        }
        if (hashMap.get(sp4Var.e) == hr4Var && ((hr4) hashMap.put(sp4Var.e, null)) != null && uq4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + sp4Var);
        }
    }

    @Override // yv2
    public final boolean g1() {
        return false;
    }

    @Override // ny8
    public final Object get() {
        return new m7g((Executor) ((ny8) this.a).get(), (ur9) ((ny8) this.b).get(), (qg2) ((lu6) this.c).get(), (ur9) ((ny8) this.d).get(), (byte) 24);
    }

    public final void h(rg7 rg7Var) {
        if (rg7Var instanceof xi7) {
            this.a = (xi7) rg7Var;
            return;
        }
        if (rg7Var instanceof vi7) {
            this.b = (vi7) rg7Var;
            return;
        }
        if (rg7Var instanceof yi7) {
            this.d = (yi7) rg7Var;
        } else if (rg7Var instanceof yn6) {
            ((HashSet) this.c).add((yn6) rg7Var);
        } else {
            ld6.l("Unsupported metadata");
        }
    }

    public final void h0() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            p(uptimeMillis, (long[]) it.next());
        }
        this.d = new LinkedHashMap();
    }

    @Override // fc9
    public final void i() {
        pm.i3(new bc9((e) this.a, (Context) this.b, (ave) this.c, (hf9) this.d, (byte) 2), 200L);
    }

    public final void i0(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((twf) this.d).b.a;
        if (Math.abs(chatActivityEnterView.h6 - f2) >= 0.002f) {
            chatActivityEnterView.h6 = f2;
            if (chatActivityEnterView.G2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.G2.setAlpha(chatActivityEnterView.j6 * chatActivityEnterView.h6);
        }
    }

    public final ArrayList j(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.a;
        q0(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.b;
        q0(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            pi0 pi0Var = (pi0) list.get(i);
            if (!hashMap.containsKey(pi0Var.b) && !hashMap2.containsKey(Integer.valueOf(pi0Var.c))) {
                arrayList.add(pi0Var);
            }
        }
        return arrayList;
    }

    public final void j0(float f2, float f3) {
        jwf jwfVar;
        int[] iArr = (int[]) this.b;
        int[] iArr2 = (int[]) this.a;
        twf twfVar = (twf) this.d;
        c cVar = twfVar.b;
        jwf jwfVar2 = twfVar.R;
        boolean z = (jwfVar2 == null || jwfVar2.T) ? false : true;
        if (Float.isNaN(f2) || (jwfVar = twfVar.R) == null || (twfVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        jwfVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.c).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final o50 k() {
        c17 c17Var;
        if (!((dze) this.c).p() && (c17Var = (c17) this.d) != null) {
            d7i.f(((dze) this.c).b(c17Var.a) != -1);
        }
        return new o50(this);
    }

    public final void k0(float f2) {
        twf twfVar = (twf) this.d;
        n7 n7Var = twfVar.e0;
        if (n7Var == null || Math.abs(n7Var.getAlpha() - f2) <= 0.002f) {
            return;
        }
        twfVar.e0.setAlpha(f2);
    }

    public final void l(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            V(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    @Override // yv2
    public final void l0() {
        u6a sendMessagesHelper = ((wt1) this.d).a.getSendMessagesHelper();
        nb2 nb2Var = (nb2) this.c;
        sendMessagesHelper.v0(nb2Var.getMessageObject(), null, null);
        nb2Var.W(true);
    }

    public final boolean m() {
        ChatActivityEnterView chatActivityEnterView = ((twf) this.d).b.a;
        return (chatActivityEnterView.S || pth.B(chatActivityEnterView.I3)) ? false : true;
    }

    @Override // pt4
    public final void m0(Throwable th) {
        ((a17) this.d).c.remove((ey6) this.a);
        oai.a((rl5) this.c);
    }

    @Override // yv2
    public final void m2() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add((boc) this.b);
        u6a sendMessagesHelper = ((wt1) this.d).a.getSendMessagesHelper();
        nb2 nb2Var = (nb2) this.c;
        sendMessagesHelper.v0(nb2Var.getMessageObject(), arrayList, null);
        nb2Var.W(true);
    }

    public final zm0 n(jwf jwfVar) {
        zm0 zm0Var;
        rm0 rm0Var;
        ChatActivityEnterView chatActivityEnterView = ((twf) this.d).b.a;
        float f2 = ChatActivityEnterView.s9;
        r92 I0 = chatActivityEnterView.I0();
        bn0 bn0Var = chatActivityEnterView.N1;
        if (bn0Var == null || I0 == null || (zm0Var = I0.r) == null || (rm0Var = zm0Var.w) == null) {
            return null;
        }
        return bn0Var.c(jwfVar, rm0Var, false);
    }

    public final void n0(float f2, float f3, float f4, float f5) {
        twf twfVar = (twf) this.d;
        int[] iArr = twfVar.l0;
        int[] iArr2 = twfVar.k0;
        n7 n7Var = twfVar.e0;
        if (n7Var == null || twfVar.R == null) {
            return;
        }
        int max = Math.max(1, Math.round(f4 - f2));
        int max2 = Math.max(1, Math.round(f5 - f3));
        ViewGroup.LayoutParams layoutParams = n7Var.getLayoutParams();
        if (layoutParams != null && (layoutParams.width != max || layoutParams.height != max2)) {
            layoutParams.width = max;
            layoutParams.height = max2;
            n7Var.setLayoutParams(layoutParams);
        }
        Rect clipBounds = n7Var.getClipBounds();
        if (clipBounds == null || clipBounds.width() != max || clipBounds.height() != max2 || clipBounds.left != 0 || clipBounds.top != 0) {
            n7Var.setClipBounds(new Rect(0, 0, max, max2));
        }
        twfVar.R.getLocationInWindow(iArr2);
        n7Var.getLocationInWindow(iArr);
        float translationX = iArr[0] - n7Var.getTranslationX();
        float translationY = iArr[1] - n7Var.getTranslationY();
        n7Var.setTranslationX((iArr2[0] + f2) - translationX);
        n7Var.setTranslationY((iArr2[1] + f3) - translationY);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r7 != r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r7 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(jw2 jw2Var) {
        x63 x63Var;
        int i;
        s53 s53Var;
        w73 w73Var = (w73) this.d;
        if (jw2Var instanceof x63) {
            x63Var = (x63) jw2Var;
            int i2 = x63Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                x63Var.d = i2 - TLObject.FLAG_31;
                Object obj = x63Var.b;
                i = x63Var.d;
                if (i != 0) {
                    d8i.b(obj);
                    List list = (List) this.c;
                    dx2 dx2Var = dx2.a;
                    if (list == null || list.isEmpty()) {
                        x63Var.a = this;
                        x63Var.d = 1;
                        obj = w73Var.h(false, x63Var);
                    } else {
                        ft5 c = w73Var.c();
                        a73 a73Var = new a73(w73Var, this, null);
                        x63Var.a = this;
                        x63Var.d = 2;
                        obj = c.c(a73Var, x63Var);
                    }
                    return dx2Var;
                }
                if (i == 1) {
                    this = x63Var.a;
                    d8i.b(obj);
                    s53Var = (s53) obj;
                } else {
                    if (i != 2) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = x63Var.a;
                    d8i.b(obj);
                    s53Var = (s53) obj;
                }
                ((w73) this.d).h.D(s53Var);
                return egf.a;
            }
        }
        x63Var = new x63(this, jw2Var);
        Object obj2 = x63Var.b;
        i = x63Var.d;
        if (i != 0) {
        }
        ((w73) this.d).h.D(s53Var);
        return egf.a;
    }

    @Override // pt4
    public final void onSuccess(Object obj) {
        cy6 cy6Var = (cy6) obj;
        rl5 rl5Var = (rl5) this.c;
        gz6 gz6Var = (gz6) this.b;
        a17 a17Var = (a17) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = a17Var.c;
        qg2 qg2Var = a17Var.b;
        ey6 ey6Var = (ey6) this.a;
        copyOnWriteArraySet.remove(ey6Var);
        boolean z = false;
        try {
            if (!gz6Var.i()) {
                t07 t07Var = (t07) ey6Var.e;
                t07Var.getClass();
                IBinder asBinder = t07Var.a.asBinder();
                cy6Var.getClass();
                if (qg2Var.A(ey6Var)) {
                    dog.g("MediaSessionStub", "Controller " + ey6Var + " has sent connection request multiple times");
                }
                qg2Var.f(asBinder, ey6Var, cy6Var.a, cy6Var.b);
                vz0 w = qg2Var.w(ey6Var);
                if (w == null) {
                    dog.g("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    gz6Var.t();
                    ej8 ej8Var = gz6Var.t;
                    aj8 aj8Var = gz6Var.s;
                    gz6Var.t();
                    pi8 pi8Var = cy6Var.b;
                    aj8 a0 = a17Var.a0(a17Var.b0(aj8Var));
                    if (qg2Var.A(ey6Var)) {
                        dze dzeVar = a0.j;
                        w8f w8fVar = a0.F;
                        qg2Var.P();
                        is2 is2Var = (is2) ((cu) qg2Var.c).get(ey6Var);
                        if (is2Var != null) {
                            is2Var.h = dzeVar;
                            is2Var.i = w8fVar;
                        }
                    }
                    MediaSession.Token token = ((ny6) gz6Var.h.p.b).c.b;
                    gz6Var.t();
                    xp5 xp5Var = cy6Var.c;
                    if (xp5Var == null) {
                        gz6Var.t();
                        xp5Var = gz6Var.y;
                    }
                    xp5 xp5Var2 = cy6Var.d;
                    if (xp5Var2 == null) {
                        gz6Var.t();
                        xp5Var2 = gz6Var.z;
                    }
                    gz6Var.t();
                    xp5 xp5Var3 = xp5Var;
                    da9 da9Var = gz6Var.r;
                    xp5 xp5Var4 = xp5Var2;
                    n8a n8aVar = cy6Var.a;
                    pi8 q = ej8Var.q();
                    Bundle bundle = new Bundle(gz6Var.j.a.d);
                    Bundle bundle2 = cy6Var.e;
                    if (bundle2 == null) {
                        gz6Var.t();
                        bundle2 = gz6Var.A;
                    }
                    ls2 ls2Var = new ls2(a17Var, xp5Var3, xp5Var4, da9Var, n8aVar, pi8Var, q, bundle, bundle2, a0, token);
                    if (!gz6Var.i()) {
                        try {
                            ((ql5) rl5Var).a(w.l(), ls2Var.a(ey6Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (!z) {
                            oai.a(rl5Var);
                            return;
                        } else {
                            if (gz6Var.x && gz6.j(ey6Var)) {
                                return;
                            }
                            gz6Var.e.getClass();
                            return;
                        }
                    }
                }
            }
            oai.a(rl5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                oai.a(rl5Var);
            }
            throw th;
        }
    }

    public final void p(long j, long[] jArr) {
        if (j - jArr[3] >= 2000) {
            HashSet hashSet = (HashSet) this.b;
            StringBuilder sb = new StringBuilder();
            byte b = 0;
            sb.append(jArr[0]);
            sb.append(":");
            sb.append(jArr[1]);
            if (hashSet.add(sb.toString())) {
                zf zfVar = (zf) this.c;
                long j2 = jArr[0];
                int i = (int) jArr[1];
                long j3 = jArr[3];
                int i2 = zfVar.b;
                jlb O0 = rd7.w1(i2).O0(Long.valueOf(-j2));
                db4 db4Var = new db4(j2, (O0 == null || O0.min) ? 0L : O0.access_hash, i, "list_view", null, "chat_list", null, ab4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j3) / 1000)), Utilities.b.nextLong());
                db4Var.i = Integer.valueOf((int) (j - j3));
                String i3 = ab4.i(i2);
                if (i3 != null) {
                    ab4.e.postRunnable(new va4(i3, db4Var, b));
                }
            }
        }
    }

    public final zp3 p0(String str) {
        if (str == null) {
            tag.j("input must not be null");
            return null;
        }
        cq3 cq3Var = new cq3((ArrayList) this.a, (er5) this.c, (ArrayList) this.b);
        boolean z = false;
        int i = 0;
        while (true) {
            int length = str.length();
            int i2 = i;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                char charAt = str.charAt(i2);
                if (charAt == '\n' || charAt == '\r') {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                break;
            }
            cq3Var.i(str.substring(i, i2));
            i = i2 + 1;
            if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                i = i2 + 2;
            }
        }
        if (str.length() > 0 && (i == 0 || i < str.length())) {
            cq3Var.i(str.substring(i));
        }
        cq3Var.f(cq3Var.n);
        dr5 d = cq3Var.j.d(new cu3(cq3Var.k, cq3Var.m, z, (byte) 14));
        Iterator it = cq3Var.o.iterator();
        while (it.hasNext()) {
            ((x1) it.next()).g(d);
        }
        zp3 zp3Var = (zp3) cq3Var.l.b;
        Iterator it2 = ((ArrayList) this.d).iterator();
        if (it2.hasNext()) {
            throw tm6.m(it2);
        }
        return zp3Var;
    }

    public final String q(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.a);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                l(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e2) {
            arrayList.clear();
            xc4.g(e2, true);
        }
        return TextUtils.join("", arrayList);
    }

    @Override // yv2
    public final bfc r() {
        return (bfc) this.a;
    }

    @Override // mcb
    public final int r0() {
        return 2;
    }

    public final sp4 s(String str) {
        hr4 hr4Var = (hr4) ((HashMap) this.b).get(str);
        if (hr4Var != null) {
            return hr4Var.c;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:
    
        if (r9.d(r0) != r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[Catch: all -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x008d, blocks: (B:25:0x0061, B:29:0x0071), top: B:24:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s0(jw2 jw2Var) {
        pr9 pr9Var;
        int i;
        zk7 zk7Var;
        Throwable th;
        zk7 zk7Var2;
        f8a f8aVar;
        try {
            if (jw2Var instanceof pr9) {
                pr9Var = (pr9) jw2Var;
                int i2 = pr9Var.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    pr9Var.e = i2 - TLObject.FLAG_31;
                    Object obj = pr9Var.c;
                    i = pr9Var.e;
                    egf egfVar = egf.a;
                    dx2 dx2Var = dx2.a;
                    if (i != 0) {
                        d8i.b(obj);
                        if (!(((gp2) this.b).v() instanceof rq5)) {
                            return egfVar;
                        }
                        zk7Var = (zk7) this.a;
                        pr9Var.a = this;
                        pr9Var.b = zk7Var;
                        pr9Var.e = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                fce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            zk7Var2 = pr9Var.b;
                            f8aVar = pr9Var.a;
                            try {
                                d8i.b(obj);
                                ((gp2) f8aVar.b).B(egfVar);
                                zk7Var2.f(null);
                                return egfVar;
                            } catch (Throwable th2) {
                                th = th2;
                                zk7Var2.f(null);
                                throw th;
                            }
                        }
                        zk7 zk7Var3 = pr9Var.b;
                        f8a f8aVar2 = pr9Var.a;
                        d8i.b(obj);
                        zk7Var = zk7Var3;
                        this = f8aVar2;
                    }
                    if (((gp2) this.b).v() instanceof rq5) {
                        zk7Var.f(null);
                        return egfVar;
                    }
                    pr9Var.a = this;
                    pr9Var.b = zk7Var;
                    pr9Var.e = 2;
                    if (this.o(pr9Var) != dx2Var) {
                        f8aVar = this;
                        zk7Var2 = zk7Var;
                        ((gp2) f8aVar.b).B(egfVar);
                        zk7Var2.f(null);
                        return egfVar;
                    }
                    return dx2Var;
                }
            }
            if (((gp2) this.b).v() instanceof rq5) {
            }
        } catch (Throwable th3) {
            zk7 zk7Var4 = zk7Var;
            th = th3;
            zk7Var2 = zk7Var4;
            zk7Var2.f(null);
            throw th;
        }
        pr9Var = new pr9(this, jw2Var);
        Object obj2 = pr9Var.c;
        i = pr9Var.e;
        egf egfVar2 = egf.a;
        dx2 dx2Var2 = dx2.a;
        if (i != 0) {
        }
    }

    @Override // yv2
    public final boolean t() {
        return false;
    }

    @Override // yv2
    public final boolean t0(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final boc u() {
        return (boc) this.b;
    }

    public final pi0 u0(List list) {
        pi0 pi0Var;
        HashMap hashMap = (HashMap) this.c;
        ArrayList j = j(list);
        if (j.size() < 2) {
            return (pi0) p1i.b(j, null);
        }
        Collections.sort(j, new wa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((pi0) j.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= j.size()) {
                break;
            }
            pi0 pi0Var2 = (pi0) j.get(i3);
            if (i2 == pi0Var2.c) {
                arrayList.add(new Pair(pi0Var2.b, Integer.valueOf(pi0Var2.d)));
                i3++;
            } else if (arrayList.size() == 1) {
                return (pi0) j.get(0);
            }
        }
        pi0 pi0Var3 = (pi0) hashMap.get(arrayList);
        if (pi0Var3 != null) {
            return pi0Var3;
        }
        List subList = j.subList(0, arrayList.size());
        int i4 = 0;
        for (int i5 = 0; i5 < subList.size(); i5++) {
            i4 += ((pi0) subList.get(i5)).d;
        }
        int nextInt = ((Random) this.d).nextInt(i4);
        int i6 = 0;
        while (true) {
            if (i >= subList.size()) {
                pi0Var = (pi0) p1i.c(subList);
                break;
            }
            pi0Var = (pi0) subList.get(i);
            i6 += pi0Var.d;
            if (nextInt < i6) {
                break;
            }
            i++;
        }
        hashMap.put(arrayList, pi0Var);
        return pi0Var;
    }

    public final Bundle v0(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.c;
        return bundle != null ? (Bundle) hashMap.put(str, bundle) : (Bundle) hashMap.remove(str);
    }

    @Override // mcb
    public final /* synthetic */ ccb w(int i, int i2, byte[] bArr) {
        return dja.c(this, bArr, i2);
    }

    @Override // yv2
    public final String w1(boolean z) {
        return null;
    }

    @Override // fc9
    public final void x() {
        pm.i3(new u09((e) this.a, (hf9) this.d, (byte) 22), 200L);
    }

    @Override // yv2
    public final boolean y() {
        return true;
    }

    public final sp4 z(String str) {
        for (hr4 hr4Var : ((HashMap) this.b).values()) {
            if (hr4Var != null) {
                sp4 sp4Var = hr4Var.c;
                if (!str.equals(sp4Var.e)) {
                    sp4Var = sp4Var.P.c.z(str);
                }
                if (sp4Var != null) {
                    return sp4Var;
                }
            }
        }
        return null;
    }

    @Override // yv2
    public final void C2() {
    }

    @Override // n59
    public final void D0() {
    }

    @Override // yv2
    public final void o0() {
    }

    @Override // mcb
    public final void reset() {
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

    @Override // yv2
    public final void m1(uzc uzcVar, String str) {
    }

    @Override // yv2
    public final void l2(CharSequence charSequence, String str, aw1 aw1Var) {
    }

    public /* synthetic */ f8a(Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ f8a(Object obj, Object obj2, Object obj3, Object obj4) {
        this.d = obj;
        this.a = obj2;
        this.b = obj3;
        this.c = obj4;
    }

    public f8a(String str) {
        this.b = new ArrayList();
        this.c = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.d = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.a = str;
    }

    public f8a(wo4 wo4Var) {
        this.a = wo4Var;
        this.b = null;
        this.c = dze.a;
        this.d = null;
    }

    public f8a(da9 da9Var, il7 il7Var, nf3 nf3Var, il7 il7Var2) {
        Object obj;
        if (da9Var != null) {
            obj = xp5.q(da9Var);
        } else {
            sn4 sn4Var = xp5.b;
            obj = da9.e;
        }
        this.a = obj;
        this.b = il7Var;
        this.c = nf3Var;
        this.d = il7Var2;
    }

    public f8a(JSONObject jSONObject) {
        this.a = jSONObject.getString("clientId");
        this.b = jSONObject.has("challengeAnswer") ? Base64.decode(jSONObject.getString("challengeAnswer"), 2) : null;
        this.c = jSONObject.has("body") ? Base64.decode(jSONObject.getString("body"), 2) : null;
    }

    public f8a(jq7 jq7Var, fq7 fq7Var) {
        rk7 rk7Var = new rk7();
        rk7Var.a = new int[16];
        this.c = rk7Var;
        this.a = jq7Var;
        this.b = fq7Var;
    }

    @Override // yv2
    public final void Q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // yv2
    public final void U(dsb dsbVar, String str, Object obj, boolean z, int i, int i2) {
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
