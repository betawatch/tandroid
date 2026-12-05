// default package

import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class s6d implements k39, ya9, zh9, l39 {
    public static volatile s6d f;
    public static final a48 h = new a48();
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public s6d(File file) {
        this.a = (byte) 7;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(K(bufferedReader));
        an6 an6Var = (an6) hashMap.get("content-type");
        String str = an6Var == null ? null : (String) an6Var.b.get("boundary");
        if (str != null) {
            int length = str.length() + 2;
            zm6 zm6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (zm6Var != null) {
                        zm6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(zm6Var);
                        an6 an6Var2 = (an6) zm6Var.a.get("content-location");
                        hashMap2.put(an6Var2 == null ? null : an6Var2.a, zm6Var);
                    }
                    zm6Var = new zm6();
                    zm6Var.b = (File) this.b;
                    zm6Var.a.putAll(K(bufferedReader));
                    zm6Var.c = jArr[0];
                }
            }
            if (zm6Var != null && zm6Var.c != 0 && zm6Var.d != 0) {
                arrayList.add(zm6Var);
                an6 an6Var3 = (an6) zm6Var.a.get("content-location");
                hashMap2.put(an6Var3 != null ? an6Var3.a : null, zm6Var);
            }
        }
        bufferedReader.close();
    }

    public static void b(String str, String str2, HashMap hashMap) {
        an6 an6Var = new an6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i == 0 || indexOf < 0) {
                    an6Var.a = trim;
                } else {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = zt2.m(1, 1, trim3);
                    }
                    an6Var.b.put(trim2, trim3);
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), an6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        if (trim.charAt(0) == '(') {
            Matcher matcher = o6d.A0.matcher(trim);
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
                        A(i, trim.substring(1, matcher.start()), hashMap);
                        trim = trim.substring(matcher.end()).trim();
                        if (TextUtils.isEmpty(trim)) {
                            return;
                        }
                    }
                }
            }
            if (i2 != 0) {
                throw new Exception(a10.i("Premature end of parens in ", trim));
            }
        }
        int i3 = 0;
        while (true) {
            String[] strArr = (String[]) this.e;
            if (i3 < strArr.length) {
                String str2 = strArr[i3];
                Locale locale = Locale.US;
                Matcher matcher2 = Pattern.compile("(?x)([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\[([^\\]]+?)\\])?\\s*" + Pattern.quote(str2) + "(.*)$").matcher(trim);
                if (matcher2.find()) {
                    A(i - 1, matcher2.group(3), hashMap);
                    String group = matcher2.group(2);
                    if (TextUtils.isEmpty(group)) {
                        hashMap.put(matcher2.group(1), "");
                        return;
                    } else {
                        A(i, group, hashMap);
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
                        new JSONObject(trim).toString();
                        return;
                    } catch (Exception unused2) {
                        Locale locale3 = Locale.US;
                        Matcher matcher3 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                        if (matcher3.find()) {
                            matcher3.group(1);
                            A(i - 1, matcher3.group(2), hashMap);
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
                                Matcher matcher5 = Pattern.compile("(?:var\\s+)?" + Pattern.quote(group2) + "\\s*=\\s*\\{\\s*(((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+')\\s*:\\s*function\\(.*?\\)\\s*\\{.*?\\}(?:,\\s*)?)*)\\}\\s*;").matcher((String) this.c);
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
                                    c(matcher6.group(3), matcher6.group(2).split(","));
                                }
                            }
                            if (group5 != null) {
                                if (trim.charAt(trim.length() - 1) != ')') {
                                    throw new Exception("last char not ')'");
                                }
                                if (group5.length() != 0) {
                                    for (String str4 : group5.split(",")) {
                                        A(i, str4, hashMap);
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
                            A(i - 1, matcher7.group(2), hashMap);
                            return;
                        }
                        int i4 = 0;
                        while (true) {
                            String[] strArr2 = (String[]) this.d;
                            if (i4 >= strArr2.length) {
                                Locale locale4 = Locale.US;
                                Matcher matcher8 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                if (matcher8.find()) {
                                    o(matcher8.group(1));
                                }
                                throw new Exception("Unsupported JS expression ".concat(trim));
                            }
                            String str5 = strArr2[i4];
                            Locale locale5 = Locale.US;
                            Matcher matcher9 = Pattern.compile("(.+?)" + Pattern.quote(str5) + "(.+)").matcher(trim);
                            if (matcher9.find()) {
                                boolean[] zArr = new boolean[1];
                                int i5 = i - 1;
                                B(matcher9.group(1), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(tg4.r("Premature left-side return of ", str5, " in ", trim));
                                }
                                B(matcher9.group(2), hashMap, zArr, i5);
                                if (zArr[0]) {
                                    throw new Exception(tg4.r("Premature right-side return of ", str5, " in ", trim));
                                }
                            }
                            i4++;
                        }
                    }
                }
            }
        }
    }

    public final void B(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i < 0) {
            throw new Exception("recursion limit reached");
        }
        zArr[0] = false;
        String trim = str.trim();
        Matcher matcher = o6d.y0.matcher(trim);
        if (matcher.find()) {
            trim = trim.substring(matcher.group(0).length());
        } else {
            Matcher matcher2 = o6d.z0.matcher(trim);
            if (matcher2.find()) {
                trim = trim.substring(matcher2.group(0).length());
                zArr[0] = true;
            }
        }
        A(i, trim, hashMap);
    }

    public final boolean C() {
        bw1 bw1Var = ((lvc) this.e).b.a.E3;
        if (bw1Var == null) {
            return false;
        }
        if (bw1Var.i9 != null) {
            return true;
        }
        Dialog visibleDialog = bw1Var.getVisibleDialog();
        return visibleDialog != null && visibleDialog.isShowing();
    }

    public final boolean D() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final void G(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((lvc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.e6 - f2) >= 0.002f) {
            chatActivityEnterView.e6 = f2;
            if (chatActivityEnterView.D2 == null || Float.isNaN(f2)) {
                return;
            }
            chatActivityEnterView.D2.setAlpha(chatActivityEnterView.g6 * chatActivityEnterView.e6);
        }
    }

    public final void H(float f2, float f3) {
        dvc dvcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        lvc lvcVar = (lvc) this.e;
        c cVar = lvcVar.b;
        dvc dvcVar2 = lvcVar.L;
        boolean z = (dvcVar2 == null || dvcVar2.R) ? false : true;
        if (Float.isNaN(f2) || (dvcVar = lvcVar.L) == null || (lvcVar.c == 0 && !z)) {
            cVar.g(Float.NaN, 0.0f);
            return;
        }
        dvcVar.getLocationInWindow(iArr2);
        ((ViewGroup) this.d).getLocationInWindow(iArr);
        cVar.g((f2 + iArr2[1]) - iArr[1], f3);
    }

    public final void I() {
        lvc lvcVar = (lvc) this.e;
        String trim = lvcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        ef4.b("VoiceLive: field: send " + trim.length() + " chars as text");
        lvcVar.i("field send", true);
        ChatActivityEnterView chatActivityEnterView = lvcVar.b.a;
        int i = ChatActivityEnterView.Y7;
        chatActivityEnterView.K2(trim, new ow1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        lvc lvcVar = (lvc) this.e;
        int[] iArr = lvcVar.f0;
        int[] iArr2 = lvcVar.e0;
        m7 m7Var = lvcVar.Y;
        if (m7Var == null || lvcVar.L == null) {
            return;
        }
        int max = Math.max(1, Math.round(f4 - f2));
        int max2 = Math.max(1, Math.round(f5 - f3));
        ViewGroup.LayoutParams layoutParams = m7Var.getLayoutParams();
        if (layoutParams != null && (layoutParams.width != max || layoutParams.height != max2)) {
            layoutParams.width = max;
            layoutParams.height = max2;
            m7Var.setLayoutParams(layoutParams);
        }
        Rect clipBounds = m7Var.getClipBounds();
        if (clipBounds == null || clipBounds.width() != max || clipBounds.height() != max2 || clipBounds.left != 0 || clipBounds.top != 0) {
            m7Var.setClipBounds(new Rect(0, 0, max, max2));
        }
        lvcVar.L.getLocationInWindow(iArr2);
        m7Var.getLocationInWindow(iArr);
        float translationX = iArr[0] - m7Var.getTranslationX();
        float translationY = iArr[1] - m7Var.getTranslationY();
        m7Var.setTranslationX((iArr2[0] + f2) - translationX);
        m7Var.setTranslationY((iArr2[1] + f3) - translationY);
    }

    public final HashMap K(BufferedReader bufferedReader) {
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
                            sb = tg4.s(trim3);
                            str = trim2;
                        } else {
                            b(trim2, trim3, hashMap);
                        }
                    }
                } else {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                }
            }
            b(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            b(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void L() {
        boolean z;
        if (((r6d) this.c) == null) {
            r6d r6dVar = (r6d) ((ArrayDeque) this.b).pollFirst();
            this.c = r6dVar;
            if (r6dVar != null) {
                ?? r2 = 0;
                r2 = 0;
                r2 = 0;
                r2 = 0;
                p6d p6dVar = new p6d(this, r6dVar, r2);
                this.d = p6dVar;
                pl.f3(p6dVar, 10000L);
                b49 b49Var = r6dVar.b;
                String str = b49Var.b;
                String str2 = b49Var.f;
                q6d q6dVar = new q6d(this, r6dVar);
                du9 k = w6d.k(str);
                byte[] f2 = w6d.f(str2);
                if (k != null && f2 != null) {
                    byte b = 1;
                    try {
                        z = i7d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        ef4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (w6d.y) {
                            w6d w6dVar = w6d.A;
                            if (w6dVar != null) {
                                w6dVar.q();
                                w6d.A = null;
                            }
                            try {
                                w6d w6dVar2 = new w6d(k, str2, f2);
                                w6d.A = w6dVar2;
                                w6dVar2.x = q6dVar;
                                hs hsVar = hs.f;
                                if (hsVar != null) {
                                    hsVar.d.add(w6dVar2);
                                }
                                w6dVar2.j.execute(new t6d(w6dVar2, b));
                                pl.e3(new t6d(w6dVar2, (byte) 2));
                                r2 = w6d.A.i.getLocalPort();
                            } catch (Exception e) {
                                ef4.g(e, true);
                                w6d w6dVar3 = w6d.A;
                                if (w6dVar3 != null) {
                                    w6dVar3.q();
                                    w6d.A = null;
                                }
                            }
                        }
                    }
                }
                r6dVar.d = r2;
                if (r2 == 0) {
                    p(r6dVar);
                }
            }
        }
    }

    public final void a(tt7 tt7Var) {
        ((ArrayList) this.b).add(tt7Var);
    }

    public final void c(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            B(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    public final Object clone() {
        switch (this.a) {
            case 10:
                s6d s6dVar = new s6d((byte) 10);
                s6dVar.b = new ArrayList((ArrayList) this.b);
                s6dVar.c = new ArrayList((ArrayList) this.c);
                s6dVar.d = (String) this.d;
                s6dVar.e = (String) this.e;
                return s6dVar;
            default:
                return super.clone();
        }
    }

    @Override // zh9
    public final void d() {
        pl.f3(new th9((bw1) this.b, (Activity) this.c, (hvb) this.d, (e97) this.e, (byte) 2), 200L);
    }

    public final hm0 e(dvc dvcVar) {
        hm0 hm0Var;
        zl0 zl0Var;
        ChatActivityEnterView chatActivityEnterView = ((lvc) this.e).b.a;
        int i = ChatActivityEnterView.Y7;
        ob2 F0 = chatActivityEnterView.F0();
        jm0 jm0Var = chatActivityEnterView.K1;
        if (jm0Var == null || F0 == null || (hm0Var = F0.r) == null || (zl0Var = hm0Var.w) == null) {
            return null;
        }
        return jm0Var.c(dvcVar, zl0Var, false);
    }

    @Override // zh9
    public final void f() {
        pl.f3(new gn1((bw1) this.b, (e97) this.e, (byte) 8), 200L);
    }

    public final void g(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, pl.M(14.66f));
        RectF rectF = pl.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, pl.M(14.66f));
        canvas.saveLayerAlpha(rectF, rt7.d4, 31);
        if (ag6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - pl.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            nh3 nh3Var = (nh3) arrayList.get(i2);
            M = xq8.B(4.0f, nh3Var.g, M);
            if (M < 0) {
                break;
            }
            if (ag6.a0) {
                canvas.translate(-nh3Var.g, 0.0f);
                nh3Var.a(canvas);
                canvas.translate(-pl.M(4.0f), 0.0f);
            } else {
                nh3Var.a(canvas);
                canvas.translate(pl.M(4.0f) + nh3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            nh3 nh3Var2 = (nh3) this.e;
            if (nh3Var2 == null || nh3Var2.a != size) {
                mh3 mh3Var = (mh3) this.b;
                nh3 nh3Var3 = new nh3();
                nh3Var3.a = size;
                asb asbVar = new asb(io9.j(size, "+"), 10.0f, pl.o());
                asbVar.q(mh3Var);
                nh3Var3.c = asbVar;
                int M2 = pl.M(9.32f);
                asb asbVar2 = nh3Var3.c;
                nh3Var3.g = M2 + ((int) asbVar2.c);
                asbVar2.h();
                int i3 = lvb.n8;
                nh3Var3.f = i3;
                nh3Var3.e = true;
                nh3Var3.d = lvb.w0(null, i3, false);
                this.e = nh3Var3;
                nh3Var2 = nh3Var3;
            }
            if (ag6.a0) {
                canvas.translate(-nh3Var2.g, 0.0f);
                ((nh3) this.e).a(canvas);
                canvas.translate(-pl.M(4.0f), 0.0f);
            } else {
                nh3Var2.a(canvas);
                canvas.translate(pl.M(4.0f) + ((nh3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override // l39
    public final Object get() {
        switch (this.a) {
            case 5:
                return new jm4((ml4) ((ru5) this.b).a, (vha) ((k39) this.c).get(), (jz2) ((ru5) this.d).a, (tha) ((k39) this.e).get());
            default:
                return new ofa((Executor) ((l39) this.b).get(), (uy9) ((l39) this.c).get(), (oo3) ((du9) this.d).get(), (uy9) ((l39) this.e).get());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    @Override // ya9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        float f2;
        float f3;
        ob9 ob9Var;
        lb9 k;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        ob9 ob9Var2;
        lb9 k2;
        float f8;
        int i2;
        float f9;
        float f10 = 0.0f;
        switch (this.a) {
            case 12:
                bw1 bw1Var = (bw1) this.b;
                hg0 L6 = bw1Var.L6(((e97) this.c).f1(), true);
                if (L6 instanceof ld2) {
                    ob9 ob9Var3 = ((ld2) L6).O;
                    lb9 k3 = ob9Var3.k(nb9Var);
                    if (k3 == null) {
                        f5 = 0.0f;
                        f2 = f10;
                        f3 = f5;
                        bw1Var.wb(L6, (e97) this.c, (za9) this.d, view, f2, f3, nb9Var, false, (nb9Var == null && nb9Var.a) ? true : z, z2, false);
                        ((xo8) this.e).b(false);
                        break;
                    } else {
                        f10 = ob9Var3.b + k3.w + (k3.z / 2.0f);
                        f4 = ob9Var3.c + k3.x;
                        i = k3.A;
                    }
                } else if (!(L6 instanceof em1) || (k = (ob9Var = ((em1) L6).F0).k(nb9Var)) == null) {
                    f2 = 0.0f;
                    f3 = 0.0f;
                    bw1Var.wb(L6, (e97) this.c, (za9) this.d, view, f2, f3, nb9Var, false, (nb9Var == null && nb9Var.a) ? true : z, z2, false);
                    ((xo8) this.e).b(false);
                } else {
                    f10 = ob9Var.b + k.w + (k.z / 2.0f);
                    f4 = ob9Var.c + k.x;
                    i = k.A;
                }
                f5 = (i / 2.0f) + f4;
                f2 = f10;
                f3 = f5;
                bw1Var.wb(L6, (e97) this.c, (za9) this.d, view, f2, f3, nb9Var, false, (nb9Var == null && nb9Var.a) ? true : z, z2, false);
                ((xo8) this.e).b(false);
                break;
            default:
                bw1 bw1Var2 = (bw1) this.b;
                hg0 L62 = bw1Var2.L6(((e97) this.c).f1(), true);
                if (L62 instanceof ld2) {
                    ob9 ob9Var4 = ((ld2) L62).O;
                    lb9 k4 = ob9Var4.k(nb9Var);
                    if (k4 == null) {
                        f9 = 0.0f;
                        f6 = f10;
                        f7 = f9;
                        bw1Var2.wb(L62, (e97) this.c, (za9) this.d, view, f6, f7, nb9Var, false, (nb9Var == null && nb9Var.a) ? true : z, z2, false);
                        ((y0c) this.e).b(false);
                        break;
                    } else {
                        f10 = ob9Var4.b + k4.w + (k4.z / 2.0f);
                        f8 = ob9Var4.c + k4.x;
                        i2 = k4.A;
                    }
                } else if (!(L62 instanceof em1) || (k2 = (ob9Var2 = ((em1) L62).F0).k(nb9Var)) == null) {
                    f6 = 0.0f;
                    f7 = 0.0f;
                    bw1Var2.wb(L62, (e97) this.c, (za9) this.d, view, f6, f7, nb9Var, false, (nb9Var == null && nb9Var.a) ? true : z, z2, false);
                    ((y0c) this.e).b(false);
                } else {
                    f10 = ob9Var2.b + k2.w + (k2.z / 2.0f);
                    f8 = ob9Var2.c + k2.x;
                    i2 = k2.A;
                }
                f9 = (i2 / 2.0f) + f8;
                f6 = f10;
                f7 = f9;
                bw1Var2.wb(L62, (e97) this.c, (za9) this.d, view, f6, f7, nb9Var, false, (nb9Var == null && nb9Var.a) ? true : z, z2, false);
                ((y0c) this.e).b(false);
                break;
        }
    }

    @Override // ya9
    public final boolean k() {
        byte b = this.a;
        return true;
    }

    public final void l(eu7 eu7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                tt7 tt7Var = (tt7) obj;
                IconCompat a = tt7Var.a();
                boolean z = tt7Var.d;
                Bundle bundle2 = tt7Var.a;
                Notification.Action.Builder a2 = pu7.a(a != null ? zxe.a(a, null) : null, tt7Var.h, tt7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    qu7.a(a2, z);
                }
                if (i2 >= 31) {
                    ru7.a(a2, false);
                }
                ou7.a(a2, bundle3);
                ig9[] ig9VarArr = tt7Var.c;
                if (ig9VarArr != null) {
                    for (RemoteInput remoteInput : ig9.a(ig9VarArr)) {
                        ou7.b(a2, remoteInput);
                    }
                }
                arrayList.add(ou7.c(a2));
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
        Bundle bundle4 = eu7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            eu7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    @Override // ya9
    public final boolean m() {
        byte b = this.a;
        return false;
    }

    @Override // zh9
    public final void n() {
        bw1 bw1Var = (bw1) this.b;
        bw1Var.showDialog(new mr8((e) bw1Var, 3, true));
    }

    public final String o(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.c);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                c(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            ef4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void p(r6d r6dVar) {
        if (((r6d) this.c) != r6dVar) {
            return;
        }
        p6d p6dVar = (p6d) this.d;
        if (p6dVar != null) {
            pl.r(p6dVar);
            this.d = null;
        }
        p6d p6dVar2 = (p6d) this.e;
        if (p6dVar2 != null) {
            pl.r(p6dVar2);
            this.e = null;
        }
        synchronized (w6d.y) {
            w6d w6dVar = w6d.A;
            if (w6dVar != null) {
                w6dVar.q();
                w6d.A = null;
            }
        }
        this.c = null;
        r6dVar.c.run(-1L);
        L();
    }

    @Override // ya9
    public final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final float r() {
        m7 m7Var = ((lvc) this.e).Y;
        if (m7Var == null) {
            return -1.0f;
        }
        if (m7Var.getLayout() != null) {
            return m7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    @Override // ya9
    public final void s() {
        byte b = this.a;
    }

    public final qx3 t() {
        ChatActivityEnterView chatActivityEnterView = ((lvc) this.e).b.a;
        long j = chatActivityEnterView.p7;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.R6 != j) {
            chatActivityEnterView.R6 = j;
            TLRPC.TL_availableEffect Z0 = kh7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.p7);
            chatActivityEnterView.S6 = Z0 != null ? ux3.g(Z0.emoticon) : null;
        }
        return chatActivityEnterView.S6;
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((qj4) this.e).toString();
            default:
                return super.toString();
        }
    }

    @Override // ya9
    public final boolean u() {
        byte b = this.a;
        return false;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        lvc lvcVar = (lvc) this.e;
        if (lvcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = lvcVar.b.a;
            bua buaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (buaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr3 = new int[2];
                int[] iArr4 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr3);
                buaVar.getLocationInWindow(iArr4);
                float f2 = iArr3[0] - iArr4[0];
                float f3 = iArr3[1] - iArr4[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > pl.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - pl.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((r6[0] - iArr4[0]) + rectF2.left) - pl.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= pl.M(80.0f)) {
                        return false;
                    }
                }
                lvcVar.L.getLocationInWindow(iArr2);
                ((ViewGroup) this.d).getLocationInWindow(iArr);
                rectF.offset(iArr[c] - iArr2[c], iArr[1] - iArr2[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        bw1 bw1Var = ((lvc) this.e).b.a.E3;
        if (bw1Var == null) {
            return 0.0f;
        }
        if (bw1Var.T8 != null) {
            return bw1Var.d9 * 0.2f;
        }
        return bw1Var.Z8 * (bw1Var.b9 != null ? bw1Var.c9 : 1.0f);
    }

    public final float x() {
        vy1 vy1Var = ((lvc) this.e).b.a.F0;
        return vy1Var != null ? vy1Var.getTextSize() : pl.M(18.0f);
    }

    public final boolean y() {
        bw1 bw1Var = ((lvc) this.e).b.a.E3;
        return bw1Var == null || !bw1Var.y();
    }

    public final boolean z() {
        return DictationAsr.N() && DictationAsr.P().length > 0;
    }

    private final void E() {
    }

    private final void F() {
    }

    public /* synthetic */ s6d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ s6d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public s6d(rz2 rz2Var, ka3 ka3Var, jj1 jj1Var) {
        this.a = (byte) 14;
        this.b = rz2Var;
        this.c = jj1Var;
        this.d = c4e.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        this.e = new ghd((byte) 7);
        mz5 mz5Var = (mz5) rz2Var.c().get(tj5.c);
        if (mz5Var != null) {
            mz5Var.invokeOnCompletion(new pn7(ka3Var, this, (byte) 1));
        }
    }

    public /* synthetic */ s6d(byte b, boolean z) {
        this.a = b;
    }

    public s6d(mh3 mh3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = mh3Var;
    }

    public s6d(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                break;
            case 9:
            default:
                this.b = new ArrayDeque();
                break;
            case 10:
                this.b = new ArrayList();
                this.c = new ArrayList();
                break;
        }
    }

    public s6d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = il7.b;
        if (context == null) {
            this.e = r00.f;
        }
    }

    public s6d(g93 g93Var, m93 m93Var, p48 p48Var) {
        this.a = (byte) 11;
        this.b = g93Var;
        this.c = m93Var;
        this.d = p48Var;
    }

    public s6d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new ct(0);
        int size = arrayList.size();
        int i = TLObject.FLAG_31;
        c48 c48Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            c48 c48Var2 = (c48) arrayList.get(i2);
            int i3 = c48Var2.e;
            if (i3 > i) {
                c48Var = c48Var2;
                i = i3;
            }
        }
        this.e = c48Var;
    }

    public s6d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public s6d(yf9 yf9Var, oo7 oo7Var, cq4 cq4Var, oo7 oo7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (yf9Var != null) {
            obj = rs5.q(yf9Var);
        } else {
            ps5 ps5Var = rs5.b;
            obj = yf9.e;
        }
        this.b = obj;
        this.c = oo7Var;
        this.d = cq4Var;
        this.e = oo7Var2;
    }

    public s6d(lvc lvcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = lvcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void h(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void i(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
