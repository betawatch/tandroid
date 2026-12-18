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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ipf implements h13, Continuation, tlc, apd, c12, i85, fta, i50, gb3, wy6, ve2, uc9, nd8, cn2 {
    public static ipf b;
    public final /* synthetic */ byte a;
    public static final ipf c = new ipf(1);
    public static final ipf d = new ipf(2);
    public static final ipf e = new ipf(3);
    public static final /* synthetic */ ipf f = new ipf(4);
    public static final ipf h = new ipf(5);
    public static final ipf n = new ipf(6);
    public static final ipf r = new ipf(7);
    public static final ipf s = new ipf(8);
    public static final ipf w = new ipf(9);
    public static final ipf x = new ipf(10);
    public static final /* synthetic */ ipf y = new ipf(11);
    public static final ipf H = new ipf(12);
    public static final /* synthetic */ ipf I = new ipf(13);

    public /* synthetic */ ipf(byte b2) {
        this.a = b2;
    }

    public static synchronized void A4() {
        synchronized (ipf.class) {
            if (b == null) {
                b = new ipf((byte) 0);
            }
        }
    }

    public static nsa I1(ewe eweVar) {
        return new nsa(System.currentTimeMillis() + 3600000, new z40(8), new b20(true, false, false), 10.0d, 1.2d, 60);
    }

    public static c13 i4(Editable editable, int i) {
        c13[] c13VarArr = (c13[]) editable.getSpans(0, editable.length(), c13.class);
        if (c13VarArr.length == 0) {
            return null;
        }
        for (int length = c13VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(c13VarArr[i2]) == 17) {
                c13 c13Var = c13VarArr[i2];
                if (c13Var.a == i) {
                    return c13Var;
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
                String a = b13.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new cn(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), cn.class);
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
                Object obj2 = (cn) obj;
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
                editable.setSpan(new c13(0), editable.length(), editable.length(), 17);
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
                String a2 = b13.a("language", attributes);
                if (a2 == null) {
                    a2 = b13.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = b13.a("lng", attributes);
                }
                editable.setSpan(new c13(a2), editable.length(), editable.length(), 17);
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
                    editable.setSpan(new c13(3), editable.length(), editable.length(), 17);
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
            String a3 = b13.a("class", attributes);
            if (b13.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new c13(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        c13[] c13VarArr = (c13[]) editable.getSpans(0, editable.length(), c13.class);
        for (int length2 = c13VarArr.length - 1; length2 >= 0; length2--) {
            c13 c13Var = c13VarArr[length2];
            if (editable.getSpanFlags(c13Var) == 17 && ((b2 = c13Var.a) == 2 || b2 == 3)) {
                obj = c13Var;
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

    public static void s4(JsonReader jsonReader, sz5 sz5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                zjb zjbVar = null;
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
                                    throw md8.c("The HOST string is present but empty");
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
                        zjbVar = new zjb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str == null) {
                    throw md8.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
                if (str2 == null) {
                    throw md8.c("ID field is missing in a PATHWAY-CLONE object");
                }
                if (zjbVar == null) {
                    throw md8.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                }
                sz5Var.c(new yjb(str, str2, zjbVar));
                z = true;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!z) {
            throw md8.c("The PATHWAY-CLONES array is present but empty");
        }
    }

    public static void t4(JsonReader jsonReader, sz5 sz5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (!hashSet.add(nextString)) {
                    throw md8.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
                sz5Var.c(nextString);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (hashSet.isEmpty()) {
            throw md8.c("The PATHWAY-PRIORITY array is present but empty");
        }
    }

    @Override // ve2
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // c12
    public final boolean A0() {
        return false;
    }

    @Override // wy6
    public final long B() {
        throw new NoSuchElementException();
    }

    @Override // ve2
    public final void B0(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
    }

    public final boolean C1(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // ve2
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void D0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void E(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void E1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // c12
    public final ow1 F() {
        return null;
    }

    @Override // c12
    public final boolean F0() {
        return false;
    }

    public final void F1(String str) {
        if (C1(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // ve2
    public final void G1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void H(bf2 bf2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final qt8 H1() {
        byte b2 = this.a;
        return null;
    }

    @Override // ve2
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void J1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean K() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean K1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // i50
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            nn6.k("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            nn6.k(le9.l(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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

    @Override // ve2
    public final void L0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void M0(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void M1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // c12
    public final boolean N() {
        return true;
    }

    @Override // ve2
    public final boolean O1(ug7 ug7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // ve2
    public final int P() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final String P0(bf2 bf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // ve2
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Q(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Q0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final int R(bf2 bf2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void S(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void S0() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final jx1 T() {
        byte b2 = this.a;
        return null;
    }

    @Override // ve2
    public final void T0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void U(ug7 ug7Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean U1(bf2 bf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void W(bf2 bf2Var, lb8 lb8Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void W0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void W1(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void X(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // c12
    public final boolean X0() {
        return false;
    }

    @Override // ve2
    public final void X1() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Y(int i) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Y0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void Y1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final CharacterStyle a0(bf2 bf2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // ve2
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // tlc
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    @Override // ve2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // nd8
    public final Object b1(Uri uri, mb3 mb3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(mb3Var));
        try {
            if (!jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                throw md8.c("Steering manifest JSON should be an object at root");
            }
            sz5 sz5Var = new sz5(4);
            sz5 sz5Var2 = new sz5(4);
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
                    t4(jsonReader, sz5Var);
                } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    s4(jsonReader, sz5Var2);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            hp9 g = sz5Var.g();
            if (g.isEmpty()) {
                throw md8.c("PATHWAY-PRIORITY field is missing");
            }
            akb akbVar = new akb(i, j, uri2, g, sz5Var2.g());
            jsonReader.close();
            return akbVar;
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

    @Override // ve2
    public final boolean b2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb3
    public final ib3 createDataSource() {
        return new ji4(false);
    }

    @Override // c12
    public final boolean d() {
        return false;
    }

    @Override // ve2
    public final void d0(ug7 ug7Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void d2() {
        byte b2 = this.a;
    }

    @Override // c12
    public final int e() {
        return 0;
    }

    @Override // ve2
    public final void e0(String str) {
        byte b2 = this.a;
    }

    @Override // fta
    public final nsa e1(ewe eweVar, JSONObject jSONObject) {
        return I1(eweVar);
    }

    @Override // ve2
    public final l4c e2() {
        byte b2 = this.a;
        return null;
    }

    @Override // c12
    public final TLRPC.Peer f() {
        return null;
    }

    @Override // ve2
    public final void f0(bf2 bf2Var, int i) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void f1(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void f2(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void g1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // uc9
    public final Object get() {
        r9d r9dVar = new r9d();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            ild.c("Null flags");
            return null;
        }
        hashMap.put(i29.a, new gc0(30000L, 86400000L, set));
        if (set == null) {
            ild.c("Null flags");
            return null;
        }
        hashMap.put(i29.c, new gc0(1000L, 86400000L, set));
        if (set == null) {
            ild.c("Null flags");
            return null;
        }
        Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(uaa.b)));
        if (unmodifiableSet == null) {
            ild.c("Null flags");
            return null;
        }
        hashMap.put(i29.b, new gc0(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() >= i29.values().length) {
            return new fc0(r9dVar, hashMap);
        }
        wzb.b("Not all priorities have been configured");
        return null;
    }

    @Override // ve2
    public final void h0(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean h1() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // ve2
    public final /* synthetic */ boolean i1(ug7 ug7Var) {
        byte b2 = this.a;
        return fr1.a(ug7Var);
    }

    @Override // ve2
    public final boolean j0(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean j1(bf2 bf2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void k() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void k1(bf2 bf2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void l0(bf2 bf2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void l1(rg7 rg7Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void m(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // wy6
    public final long n0() {
        throw new NoSuchElementException();
    }

    @Override // wy6
    public final boolean next() {
        return false;
    }

    @Override // ve2
    public final void o0(bf2 bf2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void p0() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void p1(bf2 bf2Var, int i) {
        byte b2 = this.a;
    }

    @Override // c12
    public final TLRPC.TL_channels_sendAsPeers q() {
        return null;
    }

    @Override // ve2
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void r() {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0451 A[ADDED_TO_REGION, LOOP:13: B:217:0x0451->B:231:0x0488, LOOP_START, PHI: r7
      0x0451: PHI (r7v19 int) = (r7v10 int), (r7v20 int) binds: [B:216:0x044f, B:231:0x0488] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x036e  */
    @Override // apd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ml0 r0(String str, vg0 vg0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        ll0 ll0Var;
        int i5;
        int i6;
        int i7;
        ll0 b2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int length;
        u3b u3bVar;
        byte b3 = this.a;
        int i14 = 1;
        int i15 = 2;
        c94 c94Var = c94.a;
        byte b4 = 0;
        switch (b3) {
            case 14:
                c94 c94Var2 = c94.b;
                Charset forName = enumMap.containsKey(c94Var2) ? Charset.forName(enumMap.get(c94Var2).toString()) : null;
                int parseInt = enumMap.containsKey(c94Var) ? Integer.parseInt(enumMap.get(c94Var).toString()) : 33;
                c94 c94Var3 = c94.n;
                int parseInt2 = enumMap.containsKey(c94Var3) ? Integer.parseInt(enumMap.get(c94Var3).toString()) : 0;
                if (vg0Var == vg0.a) {
                    byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
                    zhb zhbVar = zhb.f;
                    byte b5 = 46;
                    int i16 = 3;
                    if (forName != null) {
                        rm1 a = rm1.a(forName);
                        if (a != null) {
                            int i17 = a.a[0];
                            rcc rccVar = zhbVar.e(4, 0).b;
                            if (i17 < 0) {
                                rccVar.getClass();
                                u3bVar = new u3b(rccVar, 0, 3);
                                length = 3;
                            } else if (i17 <= 999999) {
                                byte[] bytes2 = Integer.toString(i17).getBytes(StandardCharsets.ISO_8859_1);
                                int length2 = bytes2.length;
                                rccVar.getClass();
                                u3b u3bVar2 = new u3b(rccVar, length2, 3);
                                int length3 = bytes2.length;
                                int i18 = 0;
                                while (i18 < length3) {
                                    u3b u3bVar3 = new u3b(u3bVar2, bytes2[i18] - 46, 4);
                                    i18++;
                                    u3bVar2 = u3bVar3;
                                }
                                length = (bytes2.length << 2) + 3;
                                u3bVar = u3bVar2;
                            } else {
                                nn6.k("ECI code must be between 0 and 999999");
                            }
                            zhbVar = new zhb(u3bVar, zhbVar.a, 0, zhbVar.d + length);
                        } else {
                            nn6.j(forName, "No ECI code for character set ");
                        }
                    }
                    List<zhb> singletonList = Collections.singletonList(zhbVar);
                    int i19 = 0;
                    while (true) {
                        if (i19 < bytes.length) {
                            int i20 = i19 + 1;
                            byte b6 = i20 < bytes.length ? bytes[i20] : b4;
                            byte b7 = bytes[i19];
                            if (b7 == 13) {
                                if (b6 == 10) {
                                    i12 = i15;
                                }
                                i12 = 0;
                            } else if (b7 == 44) {
                                if (b6 == 32) {
                                    i12 = r7;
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
                                for (zhb zhbVar2 : singletonList) {
                                    zhb b8 = zhbVar2.b(i19);
                                    linkedList.add(b8.d(r7, i12));
                                    if (zhbVar2.a != r7) {
                                        linkedList.add(b8.e(r7, i12));
                                    }
                                    if (i12 == 3 || i12 == r7) {
                                        linkedList.add(b8.d(i15, 16 - i12).d(i15, i14));
                                    }
                                    if (zhbVar2.c > 0) {
                                        linkedList.add(zhbVar2.a(i19).a(i20));
                                    }
                                }
                                singletonList = fr5.a(linkedList);
                                i13 = i14;
                                i19 = i20;
                            } else {
                                LinkedList linkedList2 = new LinkedList();
                                for (zhb zhbVar3 : singletonList) {
                                    char c2 = (char) (bytes[i19] & 255);
                                    int[][] iArr = fr5.c;
                                    int i21 = zhbVar3.a;
                                    int i22 = iArr[i21][c2] > 0 ? i14 : 0;
                                    int i23 = i14;
                                    int i24 = 0;
                                    zhb zhbVar4 = null;
                                    while (i24 <= r7) {
                                        int i25 = iArr[i24][c2];
                                        if (i25 > 0) {
                                            if (zhbVar4 == null) {
                                                zhbVar4 = zhbVar3.b(i19);
                                            }
                                            zhb zhbVar5 = zhbVar4;
                                            if (i22 == 0 || i24 == i21 || i24 == i15) {
                                                linkedList2.add(zhbVar5.d(i24, i25));
                                            }
                                            if (i22 == 0 && fr5.d[i21][i24] >= 0) {
                                                linkedList2.add(zhbVar5.e(i24, i25));
                                            }
                                            zhbVar4 = zhbVar5;
                                        }
                                        i24++;
                                        i15 = 2;
                                        r7 = 4;
                                    }
                                    if (zhbVar3.c > 0 || iArr[i21][c2] == 0) {
                                        linkedList2.add(zhbVar3.a(i19));
                                    }
                                    i14 = i23;
                                    i15 = 2;
                                    r7 = 4;
                                }
                                i13 = i14;
                                singletonList = fr5.a(linkedList2);
                            }
                            i19++;
                            i14 = i13;
                            i15 = 2;
                            r7 = 4;
                            b4 = 0;
                            b5 = 46;
                        } else {
                            int i26 = i14;
                            zhb zhbVar6 = (zhb) Collections.min(singletonList, new n67((byte) 8));
                            zhbVar6.getClass();
                            ArrayList arrayList = new ArrayList();
                            for (rcc rccVar2 = zhbVar6.b(bytes.length).b; rccVar2 != null; rccVar2 = rccVar2.a) {
                                arrayList.add(rccVar2);
                            }
                            ll0 ll0Var2 = new ll0();
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                ((rcc) arrayList.get(size)).a(ll0Var2, bytes);
                            }
                            int i27 = ll0Var2.b;
                            int i28 = 11;
                            int z = ny6.z(i27, parseInt, 100, 11);
                            int i29 = i27 + z;
                            int[] iArr2 = zyd.a;
                            if (parseInt2 != 0) {
                                i5 = parseInt2 < 0 ? i26 : 0;
                                i6 = Math.abs(parseInt2);
                                if (i6 <= (i5 != 0 ? 4 : 32)) {
                                    i7 = ((i5 != 0 ? 88 : v18.w1) + (i6 << 4)) * i6;
                                    i4 = iArr2[i6];
                                    int i30 = i7 - (i7 % i4);
                                    ll0Var = zyd.c(ll0Var2, i4);
                                    int i31 = ll0Var.b;
                                    if (z + i31 <= i30) {
                                        if (i5 != 0 && i31 > (i4 << 6)) {
                                            nn6.k("Data to large for user specified layer");
                                        }
                                        ll0 b9 = zyd.b(ll0Var, i7, i4);
                                        int i32 = ll0Var.b / i4;
                                        ll0 ll0Var3 = new ll0();
                                        if (i5 == 0) {
                                            ll0Var3.b(i6 - 1, 2);
                                            ll0Var3.b(i32 - 1, 6);
                                            b2 = zyd.b(ll0Var3, 28, 4);
                                        } else {
                                            ll0Var3.b(i6 - 1, 5);
                                            ll0Var3.b(i32 - 1, 11);
                                            b2 = zyd.b(ll0Var3, 40, 4);
                                            i28 = 14;
                                        }
                                        int i33 = i28 + (i6 << 2);
                                        int[] iArr3 = new int[i33];
                                        if (i5 == 0) {
                                            for (int i34 = 0; i34 < i33; i34++) {
                                                iArr3[i34] = i34;
                                            }
                                            i8 = i33;
                                        } else {
                                            int i35 = i33 / 2;
                                            i8 = i33 + 1 + (((i35 - 1) / 15) << 1);
                                            int i36 = i8 / 2;
                                            for (int i37 = 0; i37 < i35; i37++) {
                                                iArr3[(i35 - i37) - 1] = (i36 - r10) - 1;
                                                iArr3[i35 + i37] = (i37 / 15) + i37 + i36 + 1;
                                            }
                                        }
                                        ml0 ml0Var = new ml0(i8, i8);
                                        int i38 = 0;
                                        for (i9 = 0; i9 < i6; i9++) {
                                            int i39 = ((i6 - i9) << 2) + (i5 != 0 ? 9 : 12);
                                            for (int i40 = 0; i40 < i39; i40++) {
                                                int i41 = i40 << 1;
                                                for (int i42 = 0; i42 < 2; i42++) {
                                                    if (b9.d(i38 + i41 + i42)) {
                                                        int i43 = i9 << 1;
                                                        ml0Var.c(iArr3[i43 + i42], iArr3[i43 + i40]);
                                                    }
                                                    if (b9.d((i39 << 1) + i38 + i41 + i42)) {
                                                        int i44 = i9 << 1;
                                                        ml0Var.c(iArr3[i44 + i40], iArr3[((i33 - 1) - i44) - i42]);
                                                    }
                                                    if (b9.d((i39 << 2) + i38 + i41 + i42)) {
                                                        int i45 = (i33 - 1) - (i9 << 1);
                                                        ml0Var.c(iArr3[i45 - i42], iArr3[i45 - i40]);
                                                    }
                                                    if (b9.d((i39 * 6) + i38 + i41 + i42)) {
                                                        int i46 = i9 << 1;
                                                        ml0Var.c(iArr3[((i33 - 1) - i46) - i40], iArr3[i46 + i42]);
                                                    }
                                                }
                                            }
                                            i38 += i39 << 3;
                                        }
                                        int i47 = i8 / 2;
                                        int i48 = 0;
                                        if (i5 == 0) {
                                            while (i48 < 7) {
                                                int i49 = (i47 - 3) + i48;
                                                if (b2.d(i48)) {
                                                    ml0Var.c(i49, i47 - 5);
                                                }
                                                if (b2.d(i48 + 7)) {
                                                    ml0Var.c(i47 + 5, i49);
                                                }
                                                if (b2.d(20 - i48)) {
                                                    ml0Var.c(i49, i47 + 5);
                                                }
                                                if (b2.d(27 - i48)) {
                                                    ml0Var.c(i47 - 5, i49);
                                                }
                                                i48++;
                                            }
                                        } else {
                                            while (i48 < 10) {
                                                int i50 = (i48 / 5) + (i47 - 5) + i48;
                                                if (b2.d(i48)) {
                                                    ml0Var.c(i50, i47 - 7);
                                                }
                                                if (b2.d(i48 + 10)) {
                                                    ml0Var.c(i47 + 7, i50);
                                                }
                                                if (b2.d(29 - i48)) {
                                                    ml0Var.c(i50, i47 + 7);
                                                }
                                                if (b2.d(39 - i48)) {
                                                    ml0Var.c(i47 - 7, i50);
                                                }
                                                i48++;
                                            }
                                        }
                                        if (i5 == 0) {
                                            zyd.a(ml0Var, i47, 5);
                                        } else {
                                            zyd.a(ml0Var, i47, 7);
                                            int i51 = 0;
                                            int i52 = 0;
                                            while (i51 < (i33 / 2) - 1) {
                                                for (int i53 = i47 & 1; i53 < i8; i53 += 2) {
                                                    int i54 = i47 - i52;
                                                    ml0Var.c(i54, i53);
                                                    int i55 = i47 + i52;
                                                    ml0Var.c(i55, i53);
                                                    ml0Var.c(i53, i54);
                                                    ml0Var.c(i53, i55);
                                                }
                                                i51 += 15;
                                                i52 += 16;
                                            }
                                        }
                                        int i56 = ml0Var.a;
                                        i10 = ml0Var.b;
                                        int max = Math.max(0, i56);
                                        int max2 = Math.max(0, i10);
                                        int min = Math.min(max / i56, max2 / i10);
                                        int i57 = (max - (i56 * min)) / 2;
                                        int i58 = (max2 - (i10 * min)) / 2;
                                        ml0 ml0Var2 = new ml0(max, max2);
                                        i11 = 0;
                                        while (i11 < i10) {
                                            int i59 = i57;
                                            int i60 = 0;
                                            while (i60 < i56) {
                                                if (ml0Var.b(i60, i11)) {
                                                    ml0Var2.d(i59, i58, min, min);
                                                }
                                                i60++;
                                                i59 += min;
                                            }
                                            i11++;
                                            i58 += min;
                                        }
                                        return ml0Var2;
                                    }
                                    nn6.k("Data to large for user specified layer");
                                } else {
                                    nn6.k(nk4.p(parseInt2, "Illegal value ", " for layers"));
                                }
                            } else {
                                int i61 = 0;
                                ll0 ll0Var4 = null;
                                int i62 = 0;
                                while (i61 <= 32) {
                                    int i63 = i61 <= i16 ? i26 : 0;
                                    if (i63 != 0) {
                                        i = i61 + 1;
                                        i2 = 88;
                                    } else {
                                        i = i61;
                                        i2 = v18.w1;
                                    }
                                    int i64 = (i2 + (i << 4)) * i;
                                    if (i29 > i64) {
                                        i3 = i62;
                                    } else {
                                        if (ll0Var4 == null || i62 != iArr2[i]) {
                                            i3 = iArr2[i];
                                            ll0Var4 = zyd.c(ll0Var2, i3);
                                        } else {
                                            i3 = i62;
                                        }
                                        int i65 = i64 - (i64 % i3);
                                        if ((i63 == 0 || ll0Var4.b <= (i3 << 6)) && ll0Var4.b + z <= i65) {
                                            i4 = i3;
                                            ll0Var = ll0Var4;
                                            i5 = i63;
                                            i6 = i;
                                            i7 = i64;
                                            ll0 b92 = zyd.b(ll0Var, i7, i4);
                                            int i322 = ll0Var.b / i4;
                                            ll0 ll0Var32 = new ll0();
                                            if (i5 == 0) {
                                            }
                                            int i332 = i28 + (i6 << 2);
                                            int[] iArr32 = new int[i332];
                                            if (i5 == 0) {
                                            }
                                            ml0 ml0Var3 = new ml0(i8, i8);
                                            int i382 = 0;
                                            while (i9 < i6) {
                                            }
                                            int i472 = i8 / 2;
                                            int i482 = 0;
                                            if (i5 == 0) {
                                            }
                                            if (i5 == 0) {
                                            }
                                            int i562 = ml0Var3.a;
                                            i10 = ml0Var3.b;
                                            int max3 = Math.max(0, i562);
                                            int max22 = Math.max(0, i10);
                                            int min2 = Math.min(max3 / i562, max22 / i10);
                                            int i572 = (max3 - (i562 * min2)) / 2;
                                            int i582 = (max22 - (i10 * min2)) / 2;
                                            ml0 ml0Var22 = new ml0(max3, max22);
                                            i11 = 0;
                                            while (i11 < i10) {
                                            }
                                            return ml0Var22;
                                        }
                                    }
                                    i61++;
                                    i16 = 3;
                                    i62 = i3;
                                }
                                nn6.k("Data too large for an Aztec code");
                            }
                        }
                    }
                } else {
                    nn6.j(vg0Var, "Can only encode AZTEC, but got ");
                }
                return null;
            default:
                if (str.isEmpty()) {
                    nn6.k("Found empty contents");
                } else if (vg0Var == vg0.d) {
                    ma4 valueOf = enumMap.containsKey(c94Var) ? ma4.valueOf(enumMap.get(c94Var).toString()) : ma4.b;
                    c94 c94Var4 = c94.c;
                    r7 = enumMap.containsKey(c94Var4) ? Integer.parseInt(enumMap.get(c94Var4).toString()) : 4;
                    t01 t01Var = (t01) f94.b(str, valueOf, enumMap).f;
                    if (t01Var != null) {
                        int i66 = t01Var.b;
                        int i67 = t01Var.c;
                        int i68 = r7 << 1;
                        int i69 = i66 + i68;
                        int i70 = i68 + i67;
                        int max4 = Math.max(0, i69);
                        int max5 = Math.max(0, i70);
                        int min3 = Math.min(max4 / i69, max5 / i70);
                        int i71 = (max4 - (i66 * min3)) / 2;
                        int i72 = (max5 - (i67 * min3)) / 2;
                        ml0 ml0Var4 = new ml0(max4, max5);
                        int i73 = 0;
                        while (i73 < i67) {
                            int i74 = i71;
                            int i75 = 0;
                            while (i75 < i66) {
                                if (t01Var.d(i75, i73) == 1) {
                                    ml0Var4.d(i74, i72, min3, min3);
                                }
                                i75++;
                                i74 += min3;
                            }
                            i73++;
                            i72 += min3;
                        }
                        return ml0Var4;
                    }
                    wzb.a();
                } else {
                    nn6.j(vg0Var, "Can only encode QR_CODE, but got ");
                }
                return null;
        }
    }

    @Override // ve2
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        l21.u(bf2Var.getContext(), str);
    }

    @Override // ve2
    public final String t(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // ve2
    public final void t0(bf2 bf2Var, long j) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void t1(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        bp bpVar = di4.r;
        return null;
    }

    @Override // cn2
    public final long u() {
        return SystemClock.elapsedRealtime();
    }

    @Override // ve2
    public final boolean u0(bf2 bf2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final boolean u1() {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void v(bf2 bf2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final int v0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // ve2
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
        byte b2 = this.a;
    }

    @Override // c12
    public final int w0() {
        return 0;
    }

    public final void w4(String str) {
        if (C1(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override // c12
    public final TL_stories.StoryItem x0() {
        return null;
    }

    @Override // ve2
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // ve2
    public final boolean y0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // ve2
    public final void y1() {
        byte b2 = this.a;
    }

    @Override // ve2
    public final void z(bf2 bf2Var) {
        byte b2 = this.a;
    }

    @Override // c12
    public final boolean z0(long j) {
        return false;
    }

    @Override // ve2
    public final boolean z1(cn cnVar) {
        byte b2 = this.a;
        return false;
    }

    public final void z4(String str, Exception exc) {
        if (C1(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    private final void V1() {
    }

    private final void Y2() {
    }

    private final void Z1() {
    }

    private final void Z2() {
    }

    private final void k2() {
    }

    private final void l2() {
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

    @Override // c12
    public final void A1() {
    }

    @Override // c12
    public final void B1() {
    }

    @Override // c12
    public final void C() {
    }

    @Override // c12
    public final void E0() {
    }

    @Override // i85
    public final void G() {
    }

    @Override // c12
    public final void G0() {
    }

    @Override // c12
    public final void J0() {
    }

    @Override // c12
    public final void K0() {
    }

    @Override // c12
    public final void M() {
    }

    @Override // c12
    public final void O() {
    }

    @Override // i85
    public final void O0() {
    }

    @Override // c12
    public final void Z0() {
    }

    @Override // c12
    public final void a() {
    }

    @Override // c12
    public final void b0() {
    }

    @Override // c12
    public final void c() {
    }

    @Override // c12
    public final void c1() {
    }

    @Override // c12
    public final void d1() {
    }

    @Override // c12
    public final void g() {
    }

    @Override // c12
    public final void i0() {
    }

    @Override // c12
    public final void l() {
    }

    @Override // c12
    public final void n() {
    }

    @Override // c12
    public final void n1() {
    }

    @Override // c12
    public final void w() {
    }

    @Override // c12
    public final void x1() {
    }

    private final void A2(bf2 bf2Var) {
    }

    private final void B2(bf2 bf2Var) {
    }

    private final void E2(bf2 bf2Var) {
    }

    private final void F2(bf2 bf2Var) {
    }

    private final void G3(String str) {
    }

    private final void H3(String str) {
    }

    private final void I2(bf2 bf2Var) {
    }

    private final void J2(bf2 bf2Var) {
    }

    private final void M3(bf2 bf2Var) {
    }

    private final void N3(bf2 bf2Var) {
    }

    private final void Q2(bf2 bf2Var) {
    }

    private final void Q3(bf2 bf2Var) {
    }

    private final void R2(bf2 bf2Var) {
    }

    private final void R3(bf2 bf2Var) {
    }

    private final void S2(bf2 bf2Var) {
    }

    private final void S3(ug7 ug7Var) {
    }

    private final void T2(bf2 bf2Var) {
    }

    private final void T3(ug7 ug7Var) {
    }

    private final void U3(bf2 bf2Var) {
    }

    private final void V3(bf2 bf2Var) {
    }

    private final void Y3(bf2 bf2Var) {
    }

    private final void Z3(bf2 bf2Var) {
    }

    private final void g2(bf2 bf2Var) {
    }

    private final void h2(bf2 bf2Var) {
    }

    private final void i2(bf2 bf2Var) {
    }

    private final void i3(bf2 bf2Var) {
    }

    private final void j2(bf2 bf2Var) {
    }

    private final void j3(bf2 bf2Var) {
    }

    private final void m2(bf2 bf2Var) {
    }

    private final void n2(bf2 bf2Var) {
    }

    private final void o3(bf2 bf2Var) {
    }

    private final void o4(int i) {
    }

    private final void p3(bf2 bf2Var) {
    }

    private final void p4(int i) {
    }

    private final void q2(bf2 bf2Var) {
    }

    private final void q3(bf2 bf2Var) {
    }

    private final void r2(bf2 bf2Var) {
    }

    private final void r3(bf2 bf2Var) {
    }

    private final void s3(bf2 bf2Var) {
    }

    private final void t3(bf2 bf2Var) {
    }

    private final void u4(ug7 ug7Var) {
    }

    private final void v4(ug7 ug7Var) {
    }

    private final void w2(bf2 bf2Var) {
    }

    private final void w3(bf2 bf2Var) {
    }

    private final void x2(bf2 bf2Var) {
    }

    private final void x3(bf2 bf2Var) {
    }

    private final void y2(rg7 rg7Var) {
    }

    private final void z2(rg7 rg7Var) {
    }

    @Override // c12
    public final void V0(CharSequence charSequence) {
    }

    @Override // i85
    public final void g0(l85 l85Var) {
    }

    @Override // c12
    public final void h(float f2) {
    }

    @Override // c12
    public final void j(boolean z) {
    }

    @Override // c12
    public final void m1(int i) {
    }

    @Override // c12
    public final void o1(boolean z) {
    }

    @Override // c12
    public final void s0(int i) {
    }

    @Override // c12
    public final void x(boolean z) {
    }

    private final void C2(bf2 bf2Var, hs0 hs0Var) {
    }

    private final void D2(bf2 bf2Var, hs0 hs0Var) {
    }

    private final void G2(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void I3(bf2 bf2Var, long j) {
    }

    private final void J3(bf2 bf2Var, long j) {
    }

    private final void M2(bf2 bf2Var, int i) {
    }

    private final void N2(bf2 bf2Var, int i) {
    }

    private final void O2(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void P2(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void S1(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T1(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void W2(bf2 bf2Var, int i) {
    }

    private final void W3(bf2 bf2Var, lb8 lb8Var) {
    }

    private final void X2(bf2 bf2Var, int i) {
    }

    private final void X3(bf2 bf2Var, lb8 lb8Var) {
    }

    private final void a4(bf2 bf2Var, boolean z) {
    }

    private final void c4(bf2 bf2Var, boolean z) {
    }

    private final void e4(bf2 bf2Var, boolean z) {
    }

    private final void g4(bf2 bf2Var, boolean z) {
    }

    private final void k3(String str, String str2) {
    }

    private final void l3(String str, String str2) {
    }

    private final void o2(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p2(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // c12
    public final void s(float f2, int i) {
    }

    private final void A3(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B3(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void K2(bf2 bf2Var, int i, int i2) {
    }

    private final void L1(bf2 bf2Var, float f2, float f3) {
    }

    private final void L2(bf2 bf2Var, int i, int i2) {
    }

    private final void N1(bf2 bf2Var, float f2, float f3) {
    }

    private final void O3(bf2 bf2Var, float f2, float f3) {
    }

    private final void P3(bf2 bf2Var, float f2, float f3) {
    }

    private final void a3(bf2 bf2Var, float f2, float f3) {
    }

    private final void b3(bf2 bf2Var, float f2, float f3) {
    }

    private final void b4(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void d4(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void f4(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void h4(bf2 bf2Var, boolean z, boolean z2) {
    }

    private final void m3(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n3(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void u2(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    private final void u3(bf2 bf2Var, float f2, float f3) {
    }

    private final void v2(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    private final void v3(bf2 bf2Var, float f2, float f3) {
    }

    @Override // c12
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // c12
    public final void N0(View view, CharSequence charSequence, boolean z) {
    }

    private final void C3(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void D3(bf2 bf2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void E3(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void F3(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void U2(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    private final void V2(bf2 bf2Var, float f2, float f3, boolean z) {
    }

    private final void c3(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void K3(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void L3(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void e3(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void f3(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void g3(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    private final void h3(bf2 bf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // c12
    public final void o(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    private final void s2(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void t2(bf2 bf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // c12
    public final void w1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    private final void k4(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void l4(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
