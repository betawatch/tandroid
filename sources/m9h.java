// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import j$.util.DesugarCollections;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m9h implements a23, Continuation, p5e, f9f, s12, k95, ota, g60, bc3, lz6, of2, jd9, xd8, wn2 {
    public static m9h b;
    public final /* synthetic */ byte a;
    public static final m9h c = new m9h(1);
    public static final m9h d = new m9h(2);
    public static final m9h e = new m9h(3);
    public static final /* synthetic */ m9h f = new m9h(4);
    public static final m9h h = new m9h(5);
    public static final m9h n = new m9h(6);
    public static final m9h r = new m9h(7);
    public static final m9h s = new m9h(8);
    public static final m9h w = new m9h(9);
    public static final m9h x = new m9h(10);
    public static final /* synthetic */ m9h y = new m9h(11);
    public static final m9h H = new m9h(12);
    public static final /* synthetic */ m9h I = new m9h(13);

    public /* synthetic */ m9h(byte b2) {
        this.a = b2;
    }

    public static synchronized void A4() {
        synchronized (m9h.class) {
            if (b == null) {
                b = new m9h((byte) 0);
            }
        }
    }

    public static xsa D1(jgg jggVar) {
        return new xsa(System.currentTimeMillis() + 3600000, new x50(8), new a30(true, false, false), 10.0d, 1.2d, 60);
    }

    public static v13 i4(Editable editable, int i) {
        v13[] v13VarArr = (v13[]) editable.getSpans(0, editable.length(), v13.class);
        if (v13VarArr.length == 0) {
            return null;
        }
        for (int length = v13VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(v13VarArr[i2]) == 17) {
                v13 v13Var = v13VarArr[i2];
                if (v13Var.a == i) {
                    return v13Var;
                }
            }
        }
        return null;
    }

    public static boolean j4(boolean z, String str, Editable editable, Attributes attributes) {
        byte b2;
        Object obj = null;
        boolean z2 = false;
        if (str.startsWith("animated-emoji")) {
            if (z) {
                String a = u13.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new ao(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), ao.class);
                if (spans.length != 0) {
                    int length = spans.length;
                    while (true) {
                        if (length <= 0) {
                            break;
                        }
                        int i = length - 1;
                        if (editable.getSpanFlags(spans[i]) == 17) {
                            obj = spans[i];
                            break;
                        }
                        length--;
                    }
                }
                Object obj2 = (ao) obj;
                if (obj2 != null) {
                    int spanStart = editable.getSpanStart(obj2);
                    editable.removeSpan(obj2);
                    if (spanStart != editable.length()) {
                        editable.setSpan(obj2, spanStart, editable.length(), 33);
                        return true;
                    }
                    return true;
                }
            }
            return false;
        }
        if (str.equals("spoiler")) {
            if (z) {
                editable.setSpan(new v13(0), editable.length(), editable.length(), 17);
                return true;
            }
            Object i4 = i4(editable, 0);
            if (i4 != null) {
                int spanStart2 = editable.getSpanStart(i4);
                editable.removeSpan(i4);
                if (spanStart2 != editable.length()) {
                    editable.setSpan(i4, spanStart2, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (str.equals("pre")) {
            if (z) {
                String a2 = u13.a("language", attributes);
                if (a2 == null) {
                    a2 = u13.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = u13.a("lng", attributes);
                }
                editable.setSpan(new v13(a2), editable.length(), editable.length(), 17);
                return true;
            }
            Object i42 = i4(editable, 1);
            if (i42 != null) {
                int spanStart3 = editable.getSpanStart(i42);
                editable.removeSpan(i42);
                if (spanStart3 != editable.length()) {
                    editable.setSpan(i42, spanStart3, editable.length(), 33);
                    return true;
                }
                return true;
            }
            return false;
        }
        if (!str.equals("blockquote")) {
            if (str.equals("details")) {
                if (z) {
                    editable.setSpan(new v13(3), editable.length(), editable.length(), 17);
                    return true;
                }
                Object i43 = i4(editable, 3);
                if (i43 != null) {
                    int spanStart4 = editable.getSpanStart(i43);
                    editable.removeSpan(i43);
                    if (spanStart4 != editable.length()) {
                        editable.setSpan(i43, spanStart4, editable.length(), 33);
                    }
                    return true;
                }
            }
            return false;
        }
        if (z) {
            String a3 = u13.a("class", attributes);
            if (u13.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new v13(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        v13[] v13VarArr = (v13[]) editable.getSpans(0, editable.length(), v13.class);
        for (int length2 = v13VarArr.length - 1; length2 >= 0; length2--) {
            v13 v13Var = v13VarArr[length2];
            if (editable.getSpanFlags(v13Var) == 17 && ((b2 = v13Var.a) == 2 || b2 == 3)) {
                obj = v13Var;
                break;
            }
        }
        if (obj != null) {
            int spanStart5 = editable.getSpanStart(obj);
            editable.removeSpan(obj);
            if (spanStart5 != editable.length()) {
                editable.setSpan(obj, spanStart5, editable.length(), 33);
                return true;
            }
            return true;
        }
        return false;
    }

    public static void s4(JsonReader jsonReader, p06 p06Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                rkb rkbVar = null;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    if (nextName.equals("BASE-ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str = jsonReader.nextString();
                    } else if (nextName.equals("ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str2 = jsonReader.nextString();
                    } else if (nextName.equals("URI-REPLACEMENT") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                        jsonReader.beginObject();
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        String str3 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            if (nextName2.equals("HOST") && jsonReader.peek().equals(JsonToken.STRING)) {
                                str3 = jsonReader.nextString();
                                if (str3.isEmpty()) {
                                    throw wd8.c("The HOST string is present but empty");
                                }
                            } else if (nextName2.equals("PARAMS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName3 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap.put(nextName3, jsonReader.nextString());
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-VARIANT-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap2.put(nextName4, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-RENDITION-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap3.put(nextName5, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        rkbVar = new rkb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str == null) {
                    throw wd8.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
                if (str2 == null) {
                    throw wd8.c("ID field is missing in a PATHWAY-CLONE object");
                }
                if (rkbVar == null) {
                    throw wd8.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                }
                p06Var.c(new qkb(str, str2, rkbVar));
                z = true;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!z) {
            throw wd8.c("The PATHWAY-CLONES array is present but empty");
        }
    }

    public static void t4(JsonReader jsonReader, p06 p06Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (!hashSet.add(nextString)) {
                    throw wd8.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
                p06Var.c(nextString);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (hashSet.isEmpty()) {
            throw wd8.c("The PATHWAY-PRIORITY array is present but empty");
        }
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
        byte b2 = this.a;
    }

    public final boolean B1(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    public final void C1(String str) {
        if (B1(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // s12
    public final fx1 D() {
        return null;
    }

    @Override // s12
    public final boolean D0() {
        return false;
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // g60
    public final void G(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            no6.j("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            no6.j(uwb.i(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
            return;
        }
        int remaining = shortBuffer.remaining() / i3;
        int ceil = (int) Math.ceil((i2 / i) * remaining);
        int i4 = remaining - ceil;
        float f2 = ceil;
        float f3 = f2 / f2;
        float f4 = i4;
        float f5 = f4 / f4;
        while (ceil > 0 && i4 > 0) {
            if (f3 >= f5) {
                shortBuffer2.put(shortBuffer.get());
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer.get());
                }
                ceil--;
                f3 = ceil / f2;
            } else {
                shortBuffer.position(shortBuffer.position() + i3);
                i4--;
                f5 = i4 / f4;
            }
        }
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean J() {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final yt8 J1() {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void K1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean L() {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean L1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // s12
    public final boolean N() {
        return true;
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final int O() {
        byte b2 = this.a;
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void R0() {
        byte b2 = this.a;
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // of2
    public final ay1 T() {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
        byte b2 = this.a;
    }

    @Override // s12
    public final boolean U0() {
        return false;
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // xd8
    public final Object X0(Uri uri, hc3 hc3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(hc3Var));
        try {
            if (!jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                throw wd8.c("Steering manifest JSON should be an object at root");
            }
            p06 p06Var = new p06(4);
            p06 p06Var2 = new p06(4);
            jsonReader.beginObject();
            Uri uri2 = null;
            int i = 1;
            long j = -9223372036854775807L;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if (nextName.equals("VERSION") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    i = jsonReader.nextInt();
                } else if (nextName.equals("TTL") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    j = jsonReader.nextInt() * 1000;
                } else if (nextName.equals("RELOAD-URI") && jsonReader.peek().equals(JsonToken.STRING)) {
                    uri2 = Uri.parse(jsonReader.nextString());
                } else if (nextName.equals("PATHWAY-PRIORITY") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    t4(jsonReader, p06Var);
                } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    s4(jsonReader, p06Var2);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            up9 g = p06Var.g();
            if (g.isEmpty()) {
                throw wd8.c("PATHWAY-PRIORITY field is missing");
            }
            skb skbVar = new skb(i, j, uri2, g, p06Var2.g());
            jsonReader.close();
            return skbVar;
        } catch (Throwable th) {
            try {
                jsonReader.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // of2
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // p5e
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    @Override // of2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // ota
    public final xsa b1(jgg jggVar, JSONObject jSONObject) {
        return D1(jggVar);
    }

    @Override // of2
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // bc3
    public final dc3 createDataSource() {
        return new fj4(false);
    }

    @Override // s12
    public final boolean d() {
        return false;
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // s12
    public final int e() {
        return 0;
    }

    @Override // of2
    public final void e0(String str) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // s12
    public final TLRPC.Peer f() {
        return null;
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0484 A[ADDED_TO_REGION, LOOP:13: B:226:0x0484->B:240:0x04bb, LOOP_START, PHI: r7
      0x0484: PHI (r7v19 int) = (r7v10 int), (r7v20 int) binds: [B:225:0x0482, B:240:0x04bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03a1  */
    @Override // f9f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jm0 g0(String str, th0 th0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        im0 im0Var;
        int i5;
        int i6;
        int i7;
        im0 b2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int length;
        k4b k4bVar;
        byte b3 = this.a;
        int i14 = 1;
        int i15 = 2;
        ca4 ca4Var = ca4.a;
        int i16 = 4;
        byte b4 = 0;
        switch (b3) {
            case 14:
                ca4 ca4Var2 = ca4.b;
                Charset forName = enumMap.containsKey(ca4Var2) ? Charset.forName(enumMap.get(ca4Var2).toString()) : null;
                int parseInt = enumMap.containsKey(ca4Var) ? Integer.parseInt(enumMap.get(ca4Var).toString()) : 33;
                ca4 ca4Var3 = ca4.n;
                int parseInt2 = enumMap.containsKey(ca4Var3) ? Integer.parseInt(enumMap.get(ca4Var3).toString()) : 0;
                if (th0Var == th0.a) {
                    byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
                    rib ribVar = rib.f;
                    byte b5 = 46;
                    int i17 = 3;
                    if (forName != null) {
                        in1 a = in1.a(forName);
                        if (a != null) {
                            int i18 = a.a[0];
                            owd owdVar = ribVar.e(4, 0).b;
                            if (i18 < 0) {
                                owdVar.getClass();
                                k4bVar = new k4b(owdVar, 0, 3);
                                length = 3;
                            } else if (i18 <= 999999) {
                                byte[] bytes2 = Integer.toString(i18).getBytes(StandardCharsets.ISO_8859_1);
                                int length2 = bytes2.length;
                                owdVar.getClass();
                                k4b k4bVar2 = new k4b(owdVar, length2, 3);
                                int length3 = bytes2.length;
                                int i19 = 0;
                                while (i19 < length3) {
                                    k4b k4bVar3 = new k4b(k4bVar2, bytes2[i19] - 46, 4);
                                    i19++;
                                    k4bVar2 = k4bVar3;
                                }
                                length = (bytes2.length << 2) + 3;
                                k4bVar = k4bVar2;
                            } else {
                                no6.j("ECI code must be between 0 and 999999");
                            }
                            ribVar = new rib(k4bVar, ribVar.a, 0, ribVar.d + length);
                        } else {
                            no6.i(forName, "No ECI code for character set ");
                        }
                    }
                    List<rib> singletonList = Collections.singletonList(ribVar);
                    int i20 = 0;
                    while (true) {
                        if (i20 < bytes.length) {
                            int i21 = i20 + 1;
                            byte b6 = i21 < bytes.length ? bytes[i21] : b4;
                            byte b7 = bytes[i20];
                            if (b7 == 13) {
                                if (b6 == 10) {
                                    i12 = i15;
                                }
                                i12 = 0;
                            } else if (b7 == 44) {
                                if (b6 == 32) {
                                    i12 = i16;
                                }
                                i12 = 0;
                            } else if (b7 != b5) {
                                if (b7 == 58 && b6 == 32) {
                                    i12 = 5;
                                }
                                i12 = 0;
                            } else {
                                if (b6 == 32) {
                                    i12 = 3;
                                }
                                i12 = 0;
                            }
                            if (i12 > 0) {
                                LinkedList linkedList = new LinkedList();
                                for (rib ribVar2 : singletonList) {
                                    rib b8 = ribVar2.b(i20);
                                    linkedList.add(b8.d(i16, i12));
                                    if (ribVar2.a != i16) {
                                        linkedList.add(b8.e(i16, i12));
                                    }
                                    if (i12 == 3 || i12 == i16) {
                                        linkedList.add(b8.d(i15, 16 - i12).d(i15, i14));
                                    }
                                    if (ribVar2.c > 0) {
                                        linkedList.add(ribVar2.a(i20).a(i21));
                                    }
                                }
                                singletonList = bs5.a(linkedList);
                                i13 = i14;
                                i20 = i21;
                            } else {
                                LinkedList linkedList2 = new LinkedList();
                                for (rib ribVar3 : singletonList) {
                                    char c2 = (char) (bytes[i20] & 255);
                                    int[][] iArr = bs5.c;
                                    int i22 = ribVar3.a;
                                    int i23 = iArr[i22][c2] > 0 ? i14 : 0;
                                    int i24 = i14;
                                    int i25 = 0;
                                    rib ribVar4 = null;
                                    while (i25 <= i16) {
                                        int i26 = iArr[i25][c2];
                                        if (i26 > 0) {
                                            if (ribVar4 == null) {
                                                ribVar4 = ribVar3.b(i20);
                                            }
                                            rib ribVar5 = ribVar4;
                                            if (i23 == 0 || i25 == i22 || i25 == i15) {
                                                linkedList2.add(ribVar5.d(i25, i26));
                                            }
                                            if (i23 == 0 && bs5.d[i22][i25] >= 0) {
                                                linkedList2.add(ribVar5.e(i25, i26));
                                            }
                                            ribVar4 = ribVar5;
                                        }
                                        i25++;
                                        i15 = 2;
                                        i16 = 4;
                                    }
                                    if (ribVar3.c > 0 || iArr[i22][c2] == 0) {
                                        linkedList2.add(ribVar3.a(i20));
                                    }
                                    i14 = i24;
                                    i15 = 2;
                                    i16 = 4;
                                }
                                i13 = i14;
                                singletonList = bs5.a(linkedList2);
                            }
                            i20++;
                            i14 = i13;
                            i15 = 2;
                            i16 = 4;
                            b4 = 0;
                            b5 = 46;
                        } else {
                            int i27 = i14;
                            rib ribVar6 = (rib) Collections.min(singletonList, new d77((byte) 8));
                            ribVar6.getClass();
                            ArrayList arrayList = new ArrayList();
                            for (owd owdVar2 = ribVar6.b(bytes.length).b; owdVar2 != null; owdVar2 = owdVar2.a) {
                                arrayList.add(owdVar2);
                            }
                            im0 im0Var2 = new im0();
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                ((owd) arrayList.get(size)).a(im0Var2, bytes);
                            }
                            int i28 = im0Var2.b;
                            int i29 = 11;
                            int g = dd9.g(i28, parseInt, 100, 11);
                            int i30 = i28 + g;
                            int[] iArr2 = ljf.a;
                            if (parseInt2 != 0) {
                                i5 = parseInt2 < 0 ? i27 : 0;
                                i6 = Math.abs(parseInt2);
                                if (i6 <= (i5 != 0 ? 4 : 32)) {
                                    i7 = ((i5 != 0 ? 88 : q28.w1) + (i6 << 4)) * i6;
                                    i4 = iArr2[i6];
                                    int i31 = i7 - (i7 % i4);
                                    im0Var = ljf.c(im0Var2, i4);
                                    int i32 = im0Var.b;
                                    if (g + i32 <= i31) {
                                        if (i5 != 0 && i32 > (i4 << 6)) {
                                            no6.j("Data to large for user specified layer");
                                        }
                                        im0 b9 = ljf.b(im0Var, i7, i4);
                                        int i33 = im0Var.b / i4;
                                        im0 im0Var3 = new im0();
                                        if (i5 == 0) {
                                            im0Var3.b(i6 - 1, 2);
                                            im0Var3.b(i33 - 1, 6);
                                            b2 = ljf.b(im0Var3, 28, 4);
                                        } else {
                                            im0Var3.b(i6 - 1, 5);
                                            im0Var3.b(i33 - 1, 11);
                                            b2 = ljf.b(im0Var3, 40, 4);
                                            i29 = 14;
                                        }
                                        int i34 = i29 + (i6 << 2);
                                        int[] iArr3 = new int[i34];
                                        if (i5 == 0) {
                                            for (int i35 = 0; i35 < i34; i35++) {
                                                iArr3[i35] = i35;
                                            }
                                            i8 = i34;
                                        } else {
                                            int i36 = i34 / 2;
                                            i8 = i34 + 1 + (((i36 - 1) / 15) << 1);
                                            int i37 = i8 / 2;
                                            for (int i38 = 0; i38 < i36; i38++) {
                                                iArr3[(i36 - i38) - 1] = (i37 - r10) - 1;
                                                iArr3[i36 + i38] = (i38 / 15) + i38 + i37 + 1;
                                            }
                                        }
                                        jm0 jm0Var = new jm0(i8, i8);
                                        int i39 = 0;
                                        for (i9 = 0; i9 < i6; i9++) {
                                            int i40 = ((i6 - i9) << 2) + (i5 != 0 ? 9 : 12);
                                            for (int i41 = 0; i41 < i40; i41++) {
                                                int i42 = i41 << 1;
                                                for (int i43 = 0; i43 < 2; i43++) {
                                                    if (b9.d(i39 + i42 + i43)) {
                                                        int i44 = i9 << 1;
                                                        jm0Var.d(iArr3[i44 + i43], iArr3[i44 + i41]);
                                                    }
                                                    if (b9.d((i40 << 1) + i39 + i42 + i43)) {
                                                        int i45 = i9 << 1;
                                                        jm0Var.d(iArr3[i45 + i41], iArr3[((i34 - 1) - i45) - i43]);
                                                    }
                                                    if (b9.d((i40 << 2) + i39 + i42 + i43)) {
                                                        int i46 = (i34 - 1) - (i9 << 1);
                                                        jm0Var.d(iArr3[i46 - i43], iArr3[i46 - i41]);
                                                    }
                                                    if (b9.d((i40 * 6) + i39 + i42 + i43)) {
                                                        int i47 = i9 << 1;
                                                        jm0Var.d(iArr3[((i34 - 1) - i47) - i41], iArr3[i47 + i43]);
                                                    }
                                                }
                                            }
                                            i39 += i40 << 3;
                                        }
                                        int i48 = i8 / 2;
                                        int i49 = 0;
                                        if (i5 == 0) {
                                            while (i49 < 7) {
                                                int i50 = (i48 - 3) + i49;
                                                if (b2.d(i49)) {
                                                    jm0Var.d(i50, i48 - 5);
                                                }
                                                if (b2.d(i49 + 7)) {
                                                    jm0Var.d(i48 + 5, i50);
                                                }
                                                if (b2.d(20 - i49)) {
                                                    jm0Var.d(i50, i48 + 5);
                                                }
                                                if (b2.d(27 - i49)) {
                                                    jm0Var.d(i48 - 5, i50);
                                                }
                                                i49++;
                                            }
                                        } else {
                                            while (i49 < 10) {
                                                int i51 = (i49 / 5) + (i48 - 5) + i49;
                                                if (b2.d(i49)) {
                                                    jm0Var.d(i51, i48 - 7);
                                                }
                                                if (b2.d(i49 + 10)) {
                                                    jm0Var.d(i48 + 7, i51);
                                                }
                                                if (b2.d(29 - i49)) {
                                                    jm0Var.d(i51, i48 + 7);
                                                }
                                                if (b2.d(39 - i49)) {
                                                    jm0Var.d(i48 - 7, i51);
                                                }
                                                i49++;
                                            }
                                        }
                                        if (i5 == 0) {
                                            ljf.a(jm0Var, i48, 5);
                                        } else {
                                            ljf.a(jm0Var, i48, 7);
                                            int i52 = 0;
                                            int i53 = 0;
                                            while (i52 < i34 / 2) {
                                                for (int i54 = i48 & 1; i54 < i8; i54 += 2) {
                                                    int i55 = i48 - i53;
                                                    jm0Var.d(i55, i54);
                                                    int i56 = i48 + i53;
                                                    jm0Var.d(i56, i54);
                                                    jm0Var.d(i54, i55);
                                                    jm0Var.d(i54, i56);
                                                }
                                                i52 += 15;
                                                i53 += 16;
                                            }
                                        }
                                        int i57 = jm0Var.a;
                                        i10 = jm0Var.b;
                                        int max = Math.max(0, i57);
                                        int max2 = Math.max(0, i10);
                                        int min = Math.min(max / i57, max2 / i10);
                                        int i58 = (max - (i57 * min)) / 2;
                                        int i59 = (max2 - (i10 * min)) / 2;
                                        jm0 jm0Var2 = new jm0(max, max2);
                                        i11 = 0;
                                        while (i11 < i10) {
                                            int i60 = i58;
                                            int i61 = 0;
                                            while (i61 < i57) {
                                                if (jm0Var.b(i61, i11)) {
                                                    jm0Var2.e(i60, i59, min, min);
                                                }
                                                i61++;
                                                i60 += min;
                                            }
                                            i11++;
                                            i59 += min;
                                        }
                                        return jm0Var2;
                                    }
                                    no6.j("Data to large for user specified layer");
                                } else {
                                    no6.j(jl4.p(parseInt2, "Illegal value ", " for layers"));
                                }
                            } else {
                                int i62 = 0;
                                im0 im0Var4 = null;
                                int i63 = 0;
                                while (i62 <= 32) {
                                    int i64 = i62 <= i17 ? i27 : 0;
                                    if (i64 != 0) {
                                        i = i62 + 1;
                                        i2 = 88;
                                    } else {
                                        i = i62;
                                        i2 = q28.w1;
                                    }
                                    int i65 = (i2 + (i << 4)) * i;
                                    if (i30 > i65) {
                                        i3 = i63;
                                    } else {
                                        if (im0Var4 == null || i63 != iArr2[i]) {
                                            i3 = iArr2[i];
                                            im0Var4 = ljf.c(im0Var2, i3);
                                        } else {
                                            i3 = i63;
                                        }
                                        int i66 = i65 - (i65 % i3);
                                        if ((i64 == 0 || im0Var4.b <= (i3 << 6)) && im0Var4.b + g <= i66) {
                                            i4 = i3;
                                            im0Var = im0Var4;
                                            i5 = i64;
                                            i6 = i;
                                            i7 = i65;
                                            im0 b92 = ljf.b(im0Var, i7, i4);
                                            int i332 = im0Var.b / i4;
                                            im0 im0Var32 = new im0();
                                            if (i5 == 0) {
                                            }
                                            int i342 = i29 + (i6 << 2);
                                            int[] iArr32 = new int[i342];
                                            if (i5 == 0) {
                                            }
                                            jm0 jm0Var3 = new jm0(i8, i8);
                                            int i392 = 0;
                                            while (i9 < i6) {
                                            }
                                            int i482 = i8 / 2;
                                            int i492 = 0;
                                            if (i5 == 0) {
                                            }
                                            if (i5 == 0) {
                                            }
                                            int i572 = jm0Var3.a;
                                            i10 = jm0Var3.b;
                                            int max3 = Math.max(0, i572);
                                            int max22 = Math.max(0, i10);
                                            int min2 = Math.min(max3 / i572, max22 / i10);
                                            int i582 = (max3 - (i572 * min2)) / 2;
                                            int i592 = (max22 - (i10 * min2)) / 2;
                                            jm0 jm0Var22 = new jm0(max3, max22);
                                            i11 = 0;
                                            while (i11 < i10) {
                                            }
                                            return jm0Var22;
                                        }
                                    }
                                    i62++;
                                    i17 = 3;
                                    i63 = i3;
                                }
                                no6.j("Data too large for an Aztec code");
                            }
                        }
                    }
                } else {
                    no6.i(th0Var, "Can only encode AZTEC, but got ");
                }
                return null;
            default:
                if (str.isEmpty()) {
                    no6.j("Found empty contents");
                } else if (th0Var == th0.d) {
                    mb4 valueOf = enumMap.containsKey(ca4Var) ? mb4.valueOf(enumMap.get(ca4Var).toString()) : mb4.b;
                    ca4 ca4Var4 = ca4.c;
                    if (!enumMap.containsKey(ca4Var4) || (i16 = Integer.parseInt(enumMap.get(ca4Var4).toString())) >= 0) {
                        km0 km0Var = (km0) fa4.b(str, valueOf, enumMap).f;
                        if (km0Var == null) {
                            ujd.a();
                        } else if (i16 >= 0) {
                            int i67 = km0Var.b;
                            int i68 = km0Var.c;
                            long j = i16 << 1;
                            long j2 = i67 + j;
                            long j3 = i68 + j;
                            if (j2 <= 2147483647L && j3 <= 2147483647L) {
                                int i69 = (int) j2;
                                int i70 = (int) j3;
                                int max4 = Math.max(0, i69);
                                int max5 = Math.max(0, i70);
                                int min3 = Math.min(max4 / i69, max5 / i70);
                                int i71 = (max4 - (i67 * min3)) / 2;
                                int i72 = (max5 - (i68 * min3)) / 2;
                                jm0 jm0Var4 = new jm0(max4, max5);
                                int i73 = 0;
                                while (i73 < i68) {
                                    int i74 = i71;
                                    int i75 = 0;
                                    while (i75 < i67) {
                                        if (km0Var.e(i75, i73) == 1) {
                                            jm0Var4.e(i74, i72, min3, min3);
                                        }
                                        i75++;
                                        i74 += min3;
                                    }
                                    i73++;
                                    i72 += min3;
                                }
                                return jm0Var4;
                            }
                            no6.j(uwb.i(i16, "Quiet zone too large: "));
                        } else {
                            no6.j(uwb.i(i16, "Negative quiet zone is not allowed: "));
                        }
                    } else {
                        no6.j(uwb.i(i16, "Negative margin is not allowed: "));
                    }
                } else {
                    no6.i(th0Var, "Can only encode QR_CODE, but got ");
                }
                return null;
        }
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // jd9
    public final Object get() {
        wte wteVar = new wte();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            j9f.i("Null flags");
            return null;
        }
        hashMap.put(q29.a, new ed0(30000L, 86400000L, set));
        if (set == null) {
            j9f.i("Null flags");
            return null;
        }
        hashMap.put(q29.c, new ed0(1000L, 86400000L, set));
        if (set == null) {
            j9f.i("Null flags");
            return null;
        }
        Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(bba.b)));
        if (unmodifiableSet == null) {
            j9f.i("Null flags");
            return null;
        }
        hashMap.put(q29.b, new ed0(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() >= q29.values().length) {
            return new dd0(wteVar, hashMap);
        }
        ujd.b("Not all priorities have been configured");
        return null;
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean h1() {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // lz6
    public final long i0() {
        throw new NoSuchElementException();
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        byte b2 = this.a;
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void j() {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void k2() {
        byte b2 = this.a;
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final iod l2() {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // lz6
    public final boolean next() {
        return false;
    }

    @Override // of2
    public final void o0(vf2 vf2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // s12
    public final TLRPC.TL_channels_sendAsPeers p() {
        return null;
    }

    @Override // of2
    public final void p0() {
        byte b2 = this.a;
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void r() {
        byte b2 = this.a;
    }

    @Override // s12
    public final int r0() {
        return 0;
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
        byte b2 = this.a;
    }

    @Override // wn2
    public final long t() {
        return SystemClock.elapsedRealtime();
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        zp zpVar = zi4.r;
        return null;
    }

    @Override // of2
    public final String u(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // of2
    public final int u0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        f31.u(vf2Var.getContext(), str);
    }

    @Override // s12
    public final TL_stories.StoryItem v0() {
        return null;
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
        byte b2 = this.a;
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // s12
    public final boolean w0(long j) {
        return false;
    }

    @Override // of2
    public final boolean w1() {
        byte b2 = this.a;
        return false;
    }

    public final void w4(String str) {
        if (B1(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override // of2
    public final boolean x0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
        byte b2 = this.a;
    }

    @Override // lz6
    public final long y() {
        throw new NoSuchElementException();
    }

    @Override // s12
    public final boolean y0() {
        return false;
    }

    @Override // of2
    public final void z1() {
        byte b2 = this.a;
    }

    public final void z4(String str, Exception exc) {
        if (B1(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    private final void Q1() {
    }

    private final void R1() {
    }

    private final void Y2() {
    }

    private final void Z2() {
    }

    private final void b2() {
    }

    private final void f2() {
    }

    private final void m4() {
    }

    private final void n4() {
    }

    private final void q4() {
    }

    private final void r4() {
    }

    private final void x4() {
    }

    private final void y3() {
    }

    private final void y4() {
    }

    private final void z3() {
    }

    @Override // s12
    public final void B0() {
    }

    @Override // k95
    public final void C() {
    }

    @Override // s12
    public final void E0() {
    }

    @Override // s12
    public final void F0() {
    }

    @Override // s12
    public final void G0() {
    }

    @Override // s12
    public final void I() {
    }

    @Override // k95
    public final void M0() {
    }

    @Override // s12
    public final void S() {
    }

    @Override // s12
    public final void W0() {
    }

    @Override // s12
    public final void X() {
    }

    @Override // s12
    public final void Z0() {
    }

    @Override // s12
    public final void a() {
    }

    @Override // s12
    public final void b0() {
    }

    @Override // s12
    public final void c() {
    }

    @Override // s12
    public final void c1() {
    }

    @Override // s12
    public final void g() {
    }

    @Override // s12
    public final void l() {
    }

    @Override // s12
    public final void m() {
    }

    @Override // s12
    public final void m1() {
    }

    @Override // s12
    public final void p1() {
    }

    @Override // s12
    public final void s1() {
    }

    @Override // s12
    public final void v() {
    }

    @Override // s12
    public final void y1() {
    }

    @Override // s12
    public final void z() {
    }

    private final void A2(vf2 vf2Var) {
    }

    private final void B2(vf2 vf2Var) {
    }

    private final void E2(vf2 vf2Var) {
    }

    private final void F2(vf2 vf2Var) {
    }

    private final void G3(String str) {
    }

    private final void H3(String str) {
    }

    private final void I2(vf2 vf2Var) {
    }

    private final void J2(vf2 vf2Var) {
    }

    private final void M3(vf2 vf2Var) {
    }

    private final void N3(vf2 vf2Var) {
    }

    private final void Q2(vf2 vf2Var) {
    }

    private final void Q3(vf2 vf2Var) {
    }

    private final void R2(vf2 vf2Var) {
    }

    private final void R3(vf2 vf2Var) {
    }

    private final void S2(vf2 vf2Var) {
    }

    private final void S3(hh7 hh7Var) {
    }

    private final void T1(vf2 vf2Var) {
    }

    private final void T2(vf2 vf2Var) {
    }

    private final void T3(hh7 hh7Var) {
    }

    private final void U3(vf2 vf2Var) {
    }

    private final void V3(vf2 vf2Var) {
    }

    private final void X1(vf2 vf2Var) {
    }

    private final void Y3(vf2 vf2Var) {
    }

    private final void Z1(vf2 vf2Var) {
    }

    private final void Z3(vf2 vf2Var) {
    }

    private final void a2(vf2 vf2Var) {
    }

    private final void g2(vf2 vf2Var) {
    }

    private final void i3(vf2 vf2Var) {
    }

    private final void j3(vf2 vf2Var) {
    }

    private final void n2(vf2 vf2Var) {
    }

    private final void o3(vf2 vf2Var) {
    }

    private final void o4(int i) {
    }

    private final void p3(vf2 vf2Var) {
    }

    private final void p4(int i) {
    }

    private final void q2(vf2 vf2Var) {
    }

    private final void q3(vf2 vf2Var) {
    }

    private final void r2(vf2 vf2Var) {
    }

    private final void r3(vf2 vf2Var) {
    }

    private final void s3(vf2 vf2Var) {
    }

    private final void t3(vf2 vf2Var) {
    }

    private final void u4(hh7 hh7Var) {
    }

    private final void v4(hh7 hh7Var) {
    }

    private final void w2(vf2 vf2Var) {
    }

    private final void w3(vf2 vf2Var) {
    }

    private final void x2(vf2 vf2Var) {
    }

    private final void x3(vf2 vf2Var) {
    }

    private final void y2(eh7 eh7Var) {
    }

    private final void z2(eh7 eh7Var) {
    }

    @Override // s12
    public final void J0(CharSequence charSequence) {
    }

    @Override // k95
    public final void M(n95 n95Var) {
    }

    @Override // s12
    public final void d1(int i) {
    }

    @Override // s12
    public final void h(float f2) {
    }

    @Override // s12
    public final void k(boolean z) {
    }

    @Override // s12
    public final void l0(int i) {
    }

    @Override // s12
    public final void n1(boolean z) {
    }

    @Override // s12
    public final void x(boolean z) {
    }

    private final void C2(vf2 vf2Var, ct0 ct0Var) {
    }

    private final void D2(vf2 vf2Var, ct0 ct0Var) {
    }

    private final void G2(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void I3(vf2 vf2Var, long j) {
    }

    private final void J3(vf2 vf2Var, long j) {
    }

    private final void M1(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void M2(vf2 vf2Var, int i) {
    }

    private final void N2(vf2 vf2Var, int i) {
    }

    private final void O1(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O2(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void P2(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void W2(vf2 vf2Var, int i) {
    }

    private final void W3(vf2 vf2Var, hj8 hj8Var) {
    }

    private final void X2(vf2 vf2Var, int i) {
    }

    private final void X3(vf2 vf2Var, hj8 hj8Var) {
    }

    private final void a4(vf2 vf2Var, boolean z) {
    }

    private final void c4(vf2 vf2Var, boolean z) {
    }

    private final void e4(vf2 vf2Var, boolean z) {
    }

    private final void g4(vf2 vf2Var, boolean z) {
    }

    private final void k3(String str, String str2) {
    }

    private final void l3(String str, String str2) {
    }

    private final void o2(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p2(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // s12
    public final void s(float f2, int i) {
    }

    private final void A3(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B3(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void F1(vf2 vf2Var, float f2, float f3) {
    }

    private final void H1(vf2 vf2Var, float f2, float f3) {
    }

    private final void K2(vf2 vf2Var, int i, int i2) {
    }

    private final void L2(vf2 vf2Var, int i, int i2) {
    }

    private final void O3(vf2 vf2Var, float f2, float f3) {
    }

    private final void P3(vf2 vf2Var, float f2, float f3) {
    }

    private final void a3(vf2 vf2Var, float f2, float f3) {
    }

    private final void b3(vf2 vf2Var, float f2, float f3) {
    }

    private final void b4(vf2 vf2Var, boolean z, boolean z2) {
    }

    private final void d4(vf2 vf2Var, boolean z, boolean z2) {
    }

    private final void f4(vf2 vf2Var, boolean z, boolean z2) {
    }

    private final void h4(vf2 vf2Var, boolean z, boolean z2) {
    }

    private final void m3(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n3(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void u2(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    private final void u3(vf2 vf2Var, float f2, float f3) {
    }

    private final void v2(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    private final void v3(vf2 vf2Var, float f2, float f3) {
    }

    @Override // s12
    public final void I0(View view, CharSequence charSequence, boolean z) {
    }

    @Override // s12
    public final void z0(CharSequence charSequence, boolean z, boolean z2) {
    }

    private final void C3(vf2 vf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void D3(vf2 vf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void E3(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void F3(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void U2(vf2 vf2Var, float f2, float f3, boolean z) {
    }

    private final void V2(vf2 vf2Var, float f2, float f3, boolean z) {
    }

    private final void c3(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void K3(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void L3(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void e3(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void f3(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void g3(vf2 vf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void h3(vf2 vf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // s12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    private final void s2(vf2 vf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void t2(vf2 vf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // s12
    public final void o1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    private final void k4(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void l4(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
