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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mqf implements h23, Continuation, pmc, gqd, y12, p95, wta, i60, ic3, sz6, wf2, nd9, ce8, do2 {
    public static mqf b;
    public final /* synthetic */ byte a;
    public static final mqf c = new mqf(1);
    public static final mqf d = new mqf(2);
    public static final mqf e = new mqf(3);
    public static final /* synthetic */ mqf f = new mqf(4);
    public static final mqf h = new mqf(5);
    public static final mqf n = new mqf(6);
    public static final mqf r = new mqf(7);
    public static final mqf s = new mqf(8);
    public static final mqf w = new mqf(9);
    public static final mqf x = new mqf(10);
    public static final /* synthetic */ mqf y = new mqf(11);
    public static final mqf H = new mqf(12);
    public static final /* synthetic */ mqf I = new mqf(13);

    public /* synthetic */ mqf(byte b2) {
        this.a = b2;
    }

    public static synchronized void A4() {
        synchronized (mqf.class) {
            if (b == null) {
                b = new mqf((byte) 0);
            }
        }
    }

    public static eta J1(jxe jxeVar) {
        return new eta(System.currentTimeMillis() + 3600000, new z50(8), new c30(true, false, false), 10.0d, 1.2d, 60);
    }

    public static c23 i4(Editable editable, int i) {
        c23[] c23VarArr = (c23[]) editable.getSpans(0, editable.length(), c23.class);
        if (c23VarArr.length == 0) {
            return null;
        }
        for (int length = c23VarArr.length; length > 0; length--) {
            int i2 = length - 1;
            if (editable.getSpanFlags(c23VarArr[i2]) == 17) {
                c23 c23Var = c23VarArr[i2];
                if (c23Var.a == i) {
                    return c23Var;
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
                String a = b23.a("data-document-id", attributes);
                if (a != null) {
                    editable.setSpan(new co(Long.parseLong(a), (Paint.FontMetricsInt) null), editable.length(), editable.length(), 17);
                    return true;
                }
            } else {
                Object[] spans = editable.getSpans(0, editable.length(), co.class);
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
                Object obj2 = (co) obj;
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
                editable.setSpan(new c23(0), editable.length(), editable.length(), 17);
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
                String a2 = b23.a("language", attributes);
                if (a2 == null) {
                    a2 = b23.a("lang", attributes);
                }
                if (a2 == null) {
                    a2 = b23.a("lng", attributes);
                }
                editable.setSpan(new c23(a2), editable.length(), editable.length(), 17);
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
                    editable.setSpan(new c23(3), editable.length(), editable.length(), 17);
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
            String a3 = b23.a("class", attributes);
            if (b23.a("data-collapsed", attributes) != null || (a3 != null && a3.contains("telegram-collapsed-quote"))) {
                z2 = true;
            }
            editable.setSpan(new c23(z2 ? 3 : 2), editable.length(), editable.length(), 17);
            return true;
        }
        c23[] c23VarArr = (c23[]) editable.getSpans(0, editable.length(), c23.class);
        for (int length2 = c23VarArr.length - 1; length2 >= 0; length2--) {
            c23 c23Var = c23VarArr[length2];
            if (editable.getSpanFlags(c23Var) == 17 && ((b2 = c23Var.a) == 2 || b2 == 3)) {
                obj = c23Var;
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

    public static void s4(JsonReader jsonReader, v06 v06Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                ykb ykbVar = null;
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
                                    throw be8.c("The HOST string is present but empty");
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
                        ykbVar = new ykb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str == null) {
                    throw be8.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
                if (str2 == null) {
                    throw be8.c("ID field is missing in a PATHWAY-CLONE object");
                }
                if (ykbVar == null) {
                    throw be8.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                }
                v06Var.c(new xkb(str, str2, ykbVar));
                z = true;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!z) {
            throw be8.c("The PATHWAY-CLONES array is present but empty");
        }
    }

    public static void t4(JsonReader jsonReader, v06 v06Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (!hashSet.add(nextString)) {
                    throw be8.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
                v06Var.c(nextString);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (hashSet.isEmpty()) {
            throw be8.c("The PATHWAY-PRIORITY array is present but empty");
        }
    }

    @Override // wf2
    public final boolean A(dg2 dg2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // y12
    public final boolean A0() {
        return false;
    }

    @Override // sz6
    public final long B() {
        throw new NoSuchElementException();
    }

    @Override // wf2
    public final void B0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    public final boolean C1(int i) {
        return 4 <= i || Log.isLoggable("FirebaseCrashlytics", i);
    }

    @Override // wf2
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void D1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void E(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // y12
    public final boolean E0() {
        return false;
    }

    public final void E1(String str) {
        if (C1(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // wf2
    public final void F(dg2 dg2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean F0(dg2 dg2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void F1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean G() {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final cu8 G1() {
        byte b2 = this.a;
        return null;
    }

    @Override // wf2
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void H1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final boolean I1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // y12
    public final lx1 K() {
        return null;
    }

    @Override // wf2
    public final void K0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
        byte b2 = this.a;
    }

    @Override // i60
    public final void L(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i < i2) {
            to6.k("Illegal use of DownsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            to6.k(bxb.i(i3, "Illegal use of DownsampleAudioResampler. Channels:"));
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

    @Override // wf2
    public final void L0(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void M1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final int N() {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final String N0(dg2 dg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // wf2
    public final void O(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void O0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final int P(dg2 dg2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void Q(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void Q0() {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean Q1(qh7 qh7Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // wf2
    public final gy1 R() {
        byte b2 = this.a;
        return null;
    }

    @Override // wf2
    public final void R0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void S(qh7 qh7Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean T1(dg2 dg2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void U(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void U0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void V(int i) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean V1(dg2 dg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final boolean W() {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void W0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final CharacterStyle X(dg2 dg2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // y12
    public final boolean X0() {
        return false;
    }

    @Override // wf2
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // y12
    public final boolean Z() {
        return true;
    }

    @Override // wf2
    public final void Z1(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean a0() {
        byte b2 = this.a;
        return false;
    }

    @Override // ce8
    public final Object a1(Uri uri, oc3 oc3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(oc3Var));
        try {
            if (!jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                throw be8.c("Steering manifest JSON should be an object at root");
            }
            v06 v06Var = new v06(4);
            v06 v06Var2 = new v06(4);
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
                    t4(jsonReader, v06Var);
                } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    s4(jsonReader, v06Var2);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            zp9 g = v06Var.g();
            if (g.isEmpty()) {
                throw be8.c("PATHWAY-PRIORITY field is missing");
            }
            zkb zkbVar = new zkb(i, j, uri2, g, v06Var2.g());
            jsonReader.close();
            return zkbVar;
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

    @Override // wf2
    public final void a2() {
        byte b2 = this.a;
    }

    @Override // pmc
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    @Override // wf2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void b0(qh7 qh7Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void b1(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void b2(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void c0(String str) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void c1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // ic3
    public final kc3 createDataSource() {
        return new lj4(false);
    }

    @Override // y12
    public final boolean d() {
        return false;
    }

    @Override // wf2
    public final void d0(dg2 dg2Var, int i) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean d1() {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // y12
    public final int e() {
        return 0;
    }

    @Override // wf2
    public final /* synthetic */ boolean e1(qh7 qh7Var) {
        byte b2 = this.a;
        return bs1.a(qh7Var);
    }

    @Override // wf2
    public final boolean e2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final boolean f() {
        byte b2 = this.a;
        return true;
    }

    @Override // wf2
    public final void f0(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean f1(dg2 dg2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // y12
    public final TLRPC.Peer g() {
        return null;
    }

    @Override // wf2
    public final void g1(dg2 dg2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void g2() {
        byte b2 = this.a;
    }

    @Override // nd9
    public final Object get() {
        tad tadVar = new tad();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            pod.j("Null flags");
            return null;
        }
        hashMap.put(v29.a, new gd0(30000L, 86400000L, set));
        if (set == null) {
            pod.j("Null flags");
            return null;
        }
        hashMap.put(v29.c, new gd0(1000L, 86400000L, set));
        if (set == null) {
            pod.j("Null flags");
            return null;
        }
        Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(iba.b)));
        if (unmodifiableSet == null) {
            pod.j("Null flags");
            return null;
        }
        hashMap.put(v29.b, new gd0(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() >= v29.values().length) {
            return new fd0(tadVar, hashMap);
        }
        qac.g("Not all priorities have been configured");
        return null;
    }

    @Override // wf2
    public final boolean h0(dg2 dg2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final g5c h2() {
        byte b2 = this.a;
        return null;
    }

    @Override // wf2
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void i1(nh7 nh7Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void i2(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void j() {
        byte b2 = this.a;
    }

    @Override // wta
    public final eta j1(jxe jxeVar, JSONObject jSONObject) {
        return J1(jxeVar);
    }

    @Override // wf2
    public final void k(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void k0(dg2 dg2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void m0(dg2 dg2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void n0() {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void n1(dg2 dg2Var, int i) {
        byte b2 = this.a;
    }

    @Override // sz6
    public final boolean next() {
        return false;
    }

    @Override // wf2
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final boolean o0(dg2 dg2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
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
    @Override // gqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mm0 p0(String str, wh0 wh0Var, EnumMap enumMap) {
        int i;
        int i2;
        int i3;
        int i4;
        lm0 lm0Var;
        int i5;
        int i6;
        int i7;
        lm0 b2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int length;
        r4b r4bVar;
        byte b3 = this.a;
        int i14 = 1;
        int i15 = 2;
        ha4 ha4Var = ha4.a;
        byte b4 = 0;
        switch (b3) {
            case 14:
                ha4 ha4Var2 = ha4.b;
                Charset forName = enumMap.containsKey(ha4Var2) ? Charset.forName(enumMap.get(ha4Var2).toString()) : null;
                int parseInt = enumMap.containsKey(ha4Var) ? Integer.parseInt(enumMap.get(ha4Var).toString()) : 33;
                ha4 ha4Var3 = ha4.n;
                int parseInt2 = enumMap.containsKey(ha4Var3) ? Integer.parseInt(enumMap.get(ha4Var3).toString()) : 0;
                if (wh0Var == wh0.a) {
                    byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
                    yib yibVar = yib.f;
                    byte b5 = 46;
                    int i16 = 3;
                    if (forName != null) {
                        nn1 a = nn1.a(forName);
                        if (a != null) {
                            int i17 = a.a[0];
                            ndc ndcVar = yibVar.e(4, 0).b;
                            if (i17 < 0) {
                                ndcVar.getClass();
                                r4bVar = new r4b(ndcVar, 0, 3);
                                length = 3;
                            } else if (i17 <= 999999) {
                                byte[] bytes2 = Integer.toString(i17).getBytes(StandardCharsets.ISO_8859_1);
                                int length2 = bytes2.length;
                                ndcVar.getClass();
                                r4b r4bVar2 = new r4b(ndcVar, length2, 3);
                                int length3 = bytes2.length;
                                int i18 = 0;
                                while (i18 < length3) {
                                    r4b r4bVar3 = new r4b(r4bVar2, bytes2[i18] - 46, 4);
                                    i18++;
                                    r4bVar2 = r4bVar3;
                                }
                                length = (bytes2.length << 2) + 3;
                                r4bVar = r4bVar2;
                            } else {
                                to6.k("ECI code must be between 0 and 999999");
                            }
                            yibVar = new yib(r4bVar, yibVar.a, 0, yibVar.d + length);
                        } else {
                            to6.i(forName, "No ECI code for character set ");
                        }
                    }
                    List<yib> singletonList = Collections.singletonList(yibVar);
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
                                for (yib yibVar2 : singletonList) {
                                    yib b8 = yibVar2.b(i19);
                                    linkedList.add(b8.d(r7, i12));
                                    if (yibVar2.a != r7) {
                                        linkedList.add(b8.e(r7, i12));
                                    }
                                    if (i12 == 3 || i12 == r7) {
                                        linkedList.add(b8.d(i15, 16 - i12).d(i15, i14));
                                    }
                                    if (yibVar2.c > 0) {
                                        linkedList.add(yibVar2.a(i19).a(i20));
                                    }
                                }
                                singletonList = is5.a(linkedList);
                                i13 = i14;
                                i19 = i20;
                            } else {
                                LinkedList linkedList2 = new LinkedList();
                                for (yib yibVar3 : singletonList) {
                                    char c2 = (char) (bytes[i19] & 255);
                                    int[][] iArr = is5.c;
                                    int i21 = yibVar3.a;
                                    int i22 = iArr[i21][c2] > 0 ? i14 : 0;
                                    int i23 = i14;
                                    int i24 = 0;
                                    yib yibVar4 = null;
                                    while (i24 <= r7) {
                                        int i25 = iArr[i24][c2];
                                        if (i25 > 0) {
                                            if (yibVar4 == null) {
                                                yibVar4 = yibVar3.b(i19);
                                            }
                                            yib yibVar5 = yibVar4;
                                            if (i22 == 0 || i24 == i21 || i24 == i15) {
                                                linkedList2.add(yibVar5.d(i24, i25));
                                            }
                                            if (i22 == 0 && is5.d[i21][i24] >= 0) {
                                                linkedList2.add(yibVar5.e(i24, i25));
                                            }
                                            yibVar4 = yibVar5;
                                        }
                                        i24++;
                                        i15 = 2;
                                        r7 = 4;
                                    }
                                    if (yibVar3.c > 0 || iArr[i21][c2] == 0) {
                                        linkedList2.add(yibVar3.a(i19));
                                    }
                                    i14 = i23;
                                    i15 = 2;
                                    r7 = 4;
                                }
                                i13 = i14;
                                singletonList = is5.a(linkedList2);
                            }
                            i19++;
                            i14 = i13;
                            i15 = 2;
                            r7 = 4;
                            b4 = 0;
                            b5 = 46;
                        } else {
                            int i26 = i14;
                            yib yibVar6 = (yib) Collections.min(singletonList, new j77((byte) 8));
                            yibVar6.getClass();
                            ArrayList arrayList = new ArrayList();
                            for (ndc ndcVar2 = yibVar6.b(bytes.length).b; ndcVar2 != null; ndcVar2 = ndcVar2.a) {
                                arrayList.add(ndcVar2);
                            }
                            lm0 lm0Var2 = new lm0();
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                ((ndc) arrayList.get(size)).a(lm0Var2, bytes);
                            }
                            int i27 = lm0Var2.b;
                            int i28 = 11;
                            int g = hd9.g(i27, parseInt, 100, 11);
                            int i29 = i27 + g;
                            int[] iArr2 = h0e.a;
                            if (parseInt2 != 0) {
                                i5 = parseInt2 < 0 ? i26 : 0;
                                i6 = Math.abs(parseInt2);
                                if (i6 <= (i5 != 0 ? 4 : 32)) {
                                    i7 = ((i5 != 0 ? 88 : v28.w1) + (i6 << 4)) * i6;
                                    i4 = iArr2[i6];
                                    int i30 = i7 - (i7 % i4);
                                    lm0Var = h0e.c(lm0Var2, i4);
                                    int i31 = lm0Var.b;
                                    if (g + i31 <= i30) {
                                        if (i5 != 0 && i31 > (i4 << 6)) {
                                            to6.k("Data to large for user specified layer");
                                        }
                                        lm0 b9 = h0e.b(lm0Var, i7, i4);
                                        int i32 = lm0Var.b / i4;
                                        lm0 lm0Var3 = new lm0();
                                        if (i5 == 0) {
                                            lm0Var3.b(i6 - 1, 2);
                                            lm0Var3.b(i32 - 1, 6);
                                            b2 = h0e.b(lm0Var3, 28, 4);
                                        } else {
                                            lm0Var3.b(i6 - 1, 5);
                                            lm0Var3.b(i32 - 1, 11);
                                            b2 = h0e.b(lm0Var3, 40, 4);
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
                                        mm0 mm0Var = new mm0(i8, i8);
                                        int i38 = 0;
                                        for (i9 = 0; i9 < i6; i9++) {
                                            int i39 = ((i6 - i9) << 2) + (i5 != 0 ? 9 : 12);
                                            for (int i40 = 0; i40 < i39; i40++) {
                                                int i41 = i40 << 1;
                                                for (int i42 = 0; i42 < 2; i42++) {
                                                    if (b9.d(i38 + i41 + i42)) {
                                                        int i43 = i9 << 1;
                                                        mm0Var.c(iArr3[i43 + i42], iArr3[i43 + i40]);
                                                    }
                                                    if (b9.d((i39 << 1) + i38 + i41 + i42)) {
                                                        int i44 = i9 << 1;
                                                        mm0Var.c(iArr3[i44 + i40], iArr3[((i33 - 1) - i44) - i42]);
                                                    }
                                                    if (b9.d((i39 << 2) + i38 + i41 + i42)) {
                                                        int i45 = (i33 - 1) - (i9 << 1);
                                                        mm0Var.c(iArr3[i45 - i42], iArr3[i45 - i40]);
                                                    }
                                                    if (b9.d((i39 * 6) + i38 + i41 + i42)) {
                                                        int i46 = i9 << 1;
                                                        mm0Var.c(iArr3[((i33 - 1) - i46) - i40], iArr3[i46 + i42]);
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
                                                    mm0Var.c(i49, i47 - 5);
                                                }
                                                if (b2.d(i48 + 7)) {
                                                    mm0Var.c(i47 + 5, i49);
                                                }
                                                if (b2.d(20 - i48)) {
                                                    mm0Var.c(i49, i47 + 5);
                                                }
                                                if (b2.d(27 - i48)) {
                                                    mm0Var.c(i47 - 5, i49);
                                                }
                                                i48++;
                                            }
                                        } else {
                                            while (i48 < 10) {
                                                int i50 = (i48 / 5) + (i47 - 5) + i48;
                                                if (b2.d(i48)) {
                                                    mm0Var.c(i50, i47 - 7);
                                                }
                                                if (b2.d(i48 + 10)) {
                                                    mm0Var.c(i47 + 7, i50);
                                                }
                                                if (b2.d(29 - i48)) {
                                                    mm0Var.c(i50, i47 + 7);
                                                }
                                                if (b2.d(39 - i48)) {
                                                    mm0Var.c(i47 - 7, i50);
                                                }
                                                i48++;
                                            }
                                        }
                                        if (i5 == 0) {
                                            h0e.a(mm0Var, i47, 5);
                                        } else {
                                            h0e.a(mm0Var, i47, 7);
                                            int i51 = 0;
                                            int i52 = 0;
                                            while (i51 < (i33 / 2) - 1) {
                                                for (int i53 = i47 & 1; i53 < i8; i53 += 2) {
                                                    int i54 = i47 - i52;
                                                    mm0Var.c(i54, i53);
                                                    int i55 = i47 + i52;
                                                    mm0Var.c(i55, i53);
                                                    mm0Var.c(i53, i54);
                                                    mm0Var.c(i53, i55);
                                                }
                                                i51 += 15;
                                                i52 += 16;
                                            }
                                        }
                                        int i56 = mm0Var.a;
                                        i10 = mm0Var.b;
                                        int max = Math.max(0, i56);
                                        int max2 = Math.max(0, i10);
                                        int min = Math.min(max / i56, max2 / i10);
                                        int i57 = (max - (i56 * min)) / 2;
                                        int i58 = (max2 - (i10 * min)) / 2;
                                        mm0 mm0Var2 = new mm0(max, max2);
                                        i11 = 0;
                                        while (i11 < i10) {
                                            int i59 = i57;
                                            int i60 = 0;
                                            while (i60 < i56) {
                                                if (mm0Var.b(i60, i11)) {
                                                    mm0Var2.d(i59, i58, min, min);
                                                }
                                                i60++;
                                                i59 += min;
                                            }
                                            i11++;
                                            i58 += min;
                                        }
                                        return mm0Var2;
                                    }
                                    to6.k("Data to large for user specified layer");
                                } else {
                                    to6.k(pl4.p(parseInt2, "Illegal value ", " for layers"));
                                }
                            } else {
                                int i61 = 0;
                                lm0 lm0Var4 = null;
                                int i62 = 0;
                                while (i61 <= 32) {
                                    int i63 = i61 <= i16 ? i26 : 0;
                                    if (i63 != 0) {
                                        i = i61 + 1;
                                        i2 = 88;
                                    } else {
                                        i = i61;
                                        i2 = v28.w1;
                                    }
                                    int i64 = (i2 + (i << 4)) * i;
                                    if (i29 > i64) {
                                        i3 = i62;
                                    } else {
                                        if (lm0Var4 == null || i62 != iArr2[i]) {
                                            i3 = iArr2[i];
                                            lm0Var4 = h0e.c(lm0Var2, i3);
                                        } else {
                                            i3 = i62;
                                        }
                                        int i65 = i64 - (i64 % i3);
                                        if ((i63 == 0 || lm0Var4.b <= (i3 << 6)) && lm0Var4.b + g <= i65) {
                                            i4 = i3;
                                            lm0Var = lm0Var4;
                                            i5 = i63;
                                            i6 = i;
                                            i7 = i64;
                                            lm0 b92 = h0e.b(lm0Var, i7, i4);
                                            int i322 = lm0Var.b / i4;
                                            lm0 lm0Var32 = new lm0();
                                            if (i5 == 0) {
                                            }
                                            int i332 = i28 + (i6 << 2);
                                            int[] iArr32 = new int[i332];
                                            if (i5 == 0) {
                                            }
                                            mm0 mm0Var3 = new mm0(i8, i8);
                                            int i382 = 0;
                                            while (i9 < i6) {
                                            }
                                            int i472 = i8 / 2;
                                            int i482 = 0;
                                            if (i5 == 0) {
                                            }
                                            if (i5 == 0) {
                                            }
                                            int i562 = mm0Var3.a;
                                            i10 = mm0Var3.b;
                                            int max3 = Math.max(0, i562);
                                            int max22 = Math.max(0, i10);
                                            int min2 = Math.min(max3 / i562, max22 / i10);
                                            int i572 = (max3 - (i562 * min2)) / 2;
                                            int i582 = (max22 - (i10 * min2)) / 2;
                                            mm0 mm0Var22 = new mm0(max3, max22);
                                            i11 = 0;
                                            while (i11 < i10) {
                                            }
                                            return mm0Var22;
                                        }
                                    }
                                    i61++;
                                    i16 = 3;
                                    i62 = i3;
                                }
                                to6.k("Data too large for an Aztec code");
                            }
                        }
                    }
                } else {
                    to6.i(wh0Var, "Can only encode AZTEC, but got ");
                }
                return null;
            default:
                if (str.isEmpty()) {
                    to6.k("Found empty contents");
                } else if (wh0Var == wh0.d) {
                    rb4 valueOf = enumMap.containsKey(ha4Var) ? rb4.valueOf(enumMap.get(ha4Var).toString()) : rb4.b;
                    ha4 ha4Var4 = ha4.c;
                    r7 = enumMap.containsKey(ha4Var4) ? Integer.parseInt(enumMap.get(ha4Var4).toString()) : 4;
                    nm0 nm0Var = (nm0) ka4.b(str, valueOf, enumMap).f;
                    if (nm0Var != null) {
                        int i66 = nm0Var.b;
                        int i67 = nm0Var.c;
                        int i68 = r7 << 1;
                        int i69 = i66 + i68;
                        int i70 = i68 + i67;
                        int max4 = Math.max(0, i69);
                        int max5 = Math.max(0, i70);
                        int min3 = Math.min(max4 / i69, max5 / i70);
                        int i71 = (max4 - (i66 * min3)) / 2;
                        int i72 = (max5 - (i67 * min3)) / 2;
                        mm0 mm0Var4 = new mm0(max4, max5);
                        int i73 = 0;
                        while (i73 < i67) {
                            int i74 = i71;
                            int i75 = 0;
                            while (i75 < i66) {
                                if (nm0Var.e(i75, i73) == 1) {
                                    mm0Var4.d(i74, i72, min3, min3);
                                }
                                i75++;
                                i74 += min3;
                            }
                            i73++;
                            i72 += min3;
                        }
                        return mm0Var4;
                    }
                    qac.e();
                } else {
                    to6.i(wh0Var, "Can only encode QR_CODE, but got ");
                }
                return null;
        }
    }

    @Override // wf2
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void q() {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void q0(dg2 dg2Var, long j) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        k31.u(dg2Var.getContext(), str);
    }

    @Override // y12
    public final TLRPC.TL_channels_sendAsPeers r() {
        return null;
    }

    @Override // wf2
    public final boolean r0(dg2 dg2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void r1(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final String s(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // wf2
    public final int s0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // wf2
    public final boolean s1() {
        byte b2 = this.a;
        return false;
    }

    @Override // sz6
    public final long t0() {
        throw new NoSuchElementException();
    }

    @Override // wf2
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
        byte b2 = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        bq bqVar = fj4.r;
        return null;
    }

    @Override // do2
    public final long u() {
        return SystemClock.elapsedRealtime();
    }

    @Override // wf2
    public final void v(dg2 dg2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // y12
    public final int v0() {
        return 0;
    }

    @Override // wf2
    public final boolean w0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void w1() {
        byte b2 = this.a;
    }

    public final void w4(String str) {
        if (C1(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    @Override // y12
    public final TL_stories.StoryItem x0() {
        return null;
    }

    @Override // wf2
    public final boolean x1(co coVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // wf2
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // y12
    public final boolean y0(long j) {
        return false;
    }

    @Override // wf2
    public final void z(dg2 dg2Var) {
        byte b2 = this.a;
    }

    @Override // wf2
    public final void z0(dg2 dg2Var, boolean z) {
        byte b2 = this.a;
    }

    public final void z4(String str, Exception exc) {
        if (C1(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    private final void U1() {
    }

    private final void W1() {
    }

    private final void Y2() {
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

    @Override // y12
    public final void A1() {
    }

    @Override // y12
    public final void C() {
    }

    @Override // y12
    public final void D0() {
    }

    @Override // y12
    public final void G0() {
    }

    @Override // y12
    public final void I0() {
    }

    @Override // p95
    public final void J() {
    }

    @Override // y12
    public final void J0() {
    }

    @Override // y12
    public final void M() {
    }

    @Override // p95
    public final void T0() {
    }

    @Override // y12
    public final void Z0() {
    }

    @Override // y12
    public final void a() {
    }

    @Override // y12
    public final void c() {
    }

    @Override // y12
    public final void e0() {
    }

    @Override // y12
    public final void g0() {
    }

    @Override // y12
    public final void h() {
    }

    @Override // y12
    public final void h1() {
    }

    @Override // y12
    public final void j0() {
    }

    @Override // y12
    public final void k1() {
    }

    @Override // y12
    public final void m() {
    }

    @Override // y12
    public final void m1() {
    }

    @Override // y12
    public final void n() {
    }

    @Override // y12
    public final void w() {
    }

    @Override // y12
    public final void y1() {
    }

    @Override // y12
    public final void z1() {
    }

    private final void A2(dg2 dg2Var) {
    }

    private final void B2(dg2 dg2Var) {
    }

    private final void E2(dg2 dg2Var) {
    }

    private final void F2(dg2 dg2Var) {
    }

    private final void G3(String str) {
    }

    private final void H3(String str) {
    }

    private final void I2(dg2 dg2Var) {
    }

    private final void J2(dg2 dg2Var) {
    }

    private final void M3(dg2 dg2Var) {
    }

    private final void N3(dg2 dg2Var) {
    }

    private final void Q2(dg2 dg2Var) {
    }

    private final void Q3(dg2 dg2Var) {
    }

    private final void R2(dg2 dg2Var) {
    }

    private final void R3(dg2 dg2Var) {
    }

    private final void S2(dg2 dg2Var) {
    }

    private final void S3(qh7 qh7Var) {
    }

    private final void T2(dg2 dg2Var) {
    }

    private final void T3(qh7 qh7Var) {
    }

    private final void U3(dg2 dg2Var) {
    }

    private final void V3(dg2 dg2Var) {
    }

    private final void X1(dg2 dg2Var) {
    }

    private final void Y1(dg2 dg2Var) {
    }

    private final void Y3(dg2 dg2Var) {
    }

    private final void Z3(dg2 dg2Var) {
    }

    private final void c2(dg2 dg2Var) {
    }

    private final void i3(dg2 dg2Var) {
    }

    private final void j2(dg2 dg2Var) {
    }

    private final void j3(dg2 dg2Var) {
    }

    private final void m2(dg2 dg2Var) {
    }

    private final void n2(dg2 dg2Var) {
    }

    private final void o3(dg2 dg2Var) {
    }

    private final void o4(int i) {
    }

    private final void p3(dg2 dg2Var) {
    }

    private final void p4(int i) {
    }

    private final void q2(dg2 dg2Var) {
    }

    private final void q3(dg2 dg2Var) {
    }

    private final void r2(dg2 dg2Var) {
    }

    private final void r3(dg2 dg2Var) {
    }

    private final void s3(dg2 dg2Var) {
    }

    private final void t3(dg2 dg2Var) {
    }

    private final void u4(qh7 qh7Var) {
    }

    private final void v4(qh7 qh7Var) {
    }

    private final void w2(dg2 dg2Var) {
    }

    private final void w3(dg2 dg2Var) {
    }

    private final void x2(dg2 dg2Var) {
    }

    private final void x3(dg2 dg2Var) {
    }

    private final void y2(nh7 nh7Var) {
    }

    private final void z2(nh7 nh7Var) {
    }

    @Override // y12
    public final void V0(CharSequence charSequence) {
    }

    @Override // p95
    public final void Y(s95 s95Var) {
    }

    @Override // y12
    public final void i(float f2) {
    }

    @Override // y12
    public final void l(boolean z) {
    }

    @Override // y12
    public final void l1(int i) {
    }

    @Override // y12
    public final void u0(int i) {
    }

    @Override // y12
    public final void u1(boolean z) {
    }

    @Override // y12
    public final void x(boolean z) {
    }

    private final void C2(dg2 dg2Var, gt0 gt0Var) {
    }

    private final void D2(dg2 dg2Var, gt0 gt0Var) {
    }

    private final void G2(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void H2(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void I3(dg2 dg2Var, long j) {
    }

    private final void J3(dg2 dg2Var, long j) {
    }

    private final void M2(dg2 dg2Var, int i) {
    }

    private final void N2(dg2 dg2Var, int i) {
    }

    private final void O1(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void O2(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void P1(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void P2(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void W2(dg2 dg2Var, int i) {
    }

    private final void W3(dg2 dg2Var, mj8 mj8Var) {
    }

    private final void X2(dg2 dg2Var, int i) {
    }

    private final void X3(dg2 dg2Var, mj8 mj8Var) {
    }

    private final void a4(dg2 dg2Var, boolean z) {
    }

    private final void c4(dg2 dg2Var, boolean z) {
    }

    private final void e4(dg2 dg2Var, boolean z) {
    }

    private final void g4(dg2 dg2Var, boolean z) {
    }

    private final void k3(String str, String str2) {
    }

    private final void l3(String str, String str2) {
    }

    private final void o2(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void p2(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // y12
    public final void t(float f2, int i) {
    }

    private final void A3(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void B3(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void K2(dg2 dg2Var, int i, int i2) {
    }

    private final void L1(dg2 dg2Var, float f2, float f3) {
    }

    private final void L2(dg2 dg2Var, int i, int i2) {
    }

    private final void N1(dg2 dg2Var, float f2, float f3) {
    }

    private final void O3(dg2 dg2Var, float f2, float f3) {
    }

    private final void P3(dg2 dg2Var, float f2, float f3) {
    }

    private final void a3(dg2 dg2Var, float f2, float f3) {
    }

    private final void b3(dg2 dg2Var, float f2, float f3) {
    }

    private final void b4(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void d4(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void f4(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void h4(dg2 dg2Var, boolean z, boolean z2) {
    }

    private final void m3(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void n3(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void u2(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    private final void u3(dg2 dg2Var, float f2, float f3) {
    }

    private final void v2(dg2 dg2Var, TLObject tLObject, boolean z) {
    }

    private final void v3(dg2 dg2Var, float f2, float f3) {
    }

    @Override // y12
    public final void C0(CharSequence charSequence, boolean z, boolean z2) {
    }

    @Override // y12
    public final void M0(View view, CharSequence charSequence, boolean z) {
    }

    private final void C3(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void D3(dg2 dg2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void E3(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void F3(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void U2(dg2 dg2Var, float f2, float f3, boolean z) {
    }

    private final void V2(dg2 dg2Var, float f2, float f3, boolean z) {
    }

    private final void c3(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void d3(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void K3(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void L3(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void e3(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void f3(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void g3(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    private final void h3(dg2 dg2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // y12
    public final void p(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    private final void s2(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void t2(dg2 dg2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // y12
    public final void v1(int i, int i2, int i3, long j, long j2, boolean z) {
    }

    private final void k4(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void l4(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
