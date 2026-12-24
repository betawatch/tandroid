// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class klf implements ct2, OnFailureListener, xfc, ia7, e31, e8a, r40, bb4, du6, rd2, zhd, w79, q88, zl2 {
    public static klf b;
    public final /* synthetic */ byte a;
    public static final klf c = new klf((byte) 1);
    public static final klf d = new klf((byte) 2);
    public static final /* synthetic */ klf e = new klf((byte) 3);
    public static final /* synthetic */ klf f = new klf((byte) 4);
    public static final klf h = new klf((byte) 5);
    public static final klf n = new klf((byte) 6);
    public static final klf r = new klf((byte) 7);
    public static final klf s = new klf((byte) 8);
    public static final klf w = new klf((byte) 9);
    public static final klf x = new klf((byte) 10);
    public static final klf y = new klf((byte) 11);
    public static final /* synthetic */ klf E = new klf((byte) 12);

    public klf(Context context) {
        this.a = (byte) 29;
    }

    public static void G3(JsonReader jsonReader, iv5 iv5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                aeb aebVar = null;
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
                                    throw p88.c("The HOST string is present but empty");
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
                        aebVar = new aeb(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str == null) {
                    throw p88.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
                if (str2 == null) {
                    throw p88.c("ID field is missing in a PATHWAY-CLONE object");
                }
                if (aebVar == null) {
                    throw p88.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                }
                iv5Var.c(new zdb(str, str2, aebVar));
                z = true;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!z) {
            throw p88.c("The PATHWAY-CLONES array is present but empty");
        }
    }

    public static void H3(JsonReader jsonReader, iv5 iv5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (!hashSet.add(nextString)) {
                    throw p88.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
                iv5Var.c(nextString);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (hashSet.isEmpty()) {
            throw p88.c("The PATHWAY-PRIORITY array is present but empty");
        }
    }

    public static synchronized void M3() {
        synchronized (klf.class) {
            if (b == null) {
                b = new klf((byte) 0);
            }
        }
    }

    public static byte[] l3(lv5 lv5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(lv5Var.size());
        Iterator<E> it = lv5Var.iterator();
        while (it.hasNext()) {
            c73 c73Var = (c73) it.next();
            Bundle a = c73Var.a();
            Bitmap bitmap = c73Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                uaf.p(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(c73.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(a);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static oh6 u3(nh6 nh6Var, qd qdVar) {
        IOException iOException = (IOException) qdVar.c;
        if (!(iOException instanceof kp5)) {
            return null;
        }
        int i = ((kp5) iOException).c;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (nh6Var.e) {
            if (nh6Var.a(2)) {
                return new oh6(2, 60000L);
            }
            if (nh6Var.a(1)) {
                return new oh6(1, 300000L);
            }
            return null;
        }
        if (nh6Var.a(1)) {
            return new oh6(1, 300000L);
        }
        if (nh6Var.a(2)) {
            return new oh6(2, 60000L);
        }
        return null;
    }

    public static long w3(qd qdVar) {
        for (Throwable th = (IOException) qdVar.c; th != null; th = th.getCause()) {
            if ((th instanceof p88) || (th instanceof FileNotFoundException) || (th instanceof hp5) || (th instanceof xh6)) {
                return -9223372036854775807L;
            }
            if ((th instanceof aa3) && ((aa3) th).a == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((qdVar.b - 1) * 1000, 5000);
    }

    public static short x3(short s2, short s3) {
        int i = s2 + 32768;
        int i2 = s3 + 32768;
        int i3 = (i < 32768 || i2 < 32768) ? (i * i2) / 32768 : (((i + i2) << 1) - ((i * i2) / 32768)) - 65535;
        return (short) ((i3 != 65536 ? i3 : 65535) - 32768);
    }

    @Override // rd2
    public final boolean A0(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void A1(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final int B0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // rd2
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void C(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        byte b2 = this.a;
        s11.u(yd2Var.getContext(), str);
    }

    @Override // rd2
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void E1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean F1() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean G0(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void H(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void J0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void J1() {
        byte b2 = this.a;
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 1:
                Object j = ko2Var.j(new kb9(qa6.class, Executor.class));
                j.getClass();
                return new l84((Executor) j);
            default:
                ArrayList arrayList = new ArrayList(ko2Var.F(ymd.class));
                raf.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, y17.e);
                return new hpe((Context) ko2Var.b(Context.class), (ymd) arrayList.get(0));
        }
    }

    @Override // rd2
    public final boolean K1(bn bnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void L(yd2 yd2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void L0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean N() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean P() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // r40
    public final void S(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(x3(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override // rd2
    public final void S1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final int U() {
        byte b2 = this.a;
        return 0;
    }

    @Override // rd2
    public final void U0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void U1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void V(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void V0(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final qo8 V1() {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final int W(yd2 yd2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // rd2
    public final void W1(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void X(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final String X0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final boolean X1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final jw1 Y() {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final void Y0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void Z(fc7 fc7Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        byte b2 = this.a;
        return false;
    }

    @Override // du6
    public final long a() {
        throw new NoSuchElementException();
    }

    @Override // rd2
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void a1() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void a2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // xfc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // rd2
    public final boolean b() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void b0(yd2 yd2Var, n68 n68Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void b1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // du6
    public final long c() {
        throw new NoSuchElementException();
    }

    @Override // rd2
    public final void c0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // zl2
    public final long d() {
        return SystemClock.elapsedRealtime();
    }

    @Override // rd2
    public final void d0(int i) {
        byte b2 = this.a;
    }

    @Override // e31
    public final void e(f31 f31Var, p21 p21Var, ys0 ys0Var, j62 j62Var) {
        f31Var.setInOutOffset(f31Var.getMeasuredHeight());
        j62Var.accept(Float.valueOf(f31Var.getTranslationY()));
        l1b l1bVar = new l1b((Object) f31Var, f31.IN_OUT_OFFSET_Y, 0.0f);
        l1bVar.m.a(0.8f);
        l1bVar.m.b(400.0f);
        l1bVar.a(new d31(f31Var, ys0Var, (byte) 0));
        l1bVar.b(new c31(j62Var, f31Var, (byte) 1));
        l1bVar.h();
        p21Var.run();
    }

    @Override // rd2
    public final boolean e0() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void e1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean e2(fc7 fc7Var) {
        byte b2 = this.a;
        return true;
    }

    public final void f(l64 l64Var) {
        l64Var.a(h5f.class, mfe.a);
        l64Var.a(rff.class, ute.a);
        l64Var.a(p5f.class, qfe.a);
        l64Var.a(t6f.class, age.a);
        l64Var.a(e6f.class, vfe.a);
        l64Var.a(m6f.class, hge.a);
        l64Var.a(i0f.class, lae.a);
        l64Var.a(e0f.class, fae.a);
        l64Var.a(i3f.class, fee.a);
        l64Var.a(oef.class, zre.a);
        l64Var.a(yze.class, y9e.a);
        l64Var.a(sze.class, u9e.a);
        l64Var.a(i8f.class, aje.a);
        l64Var.a(hif.class, yce.a);
        l64Var.a(u2f.class, qde.a);
        l64Var.a(e2f.class, sce.a);
        l64Var.a(o8f.class, fje.a);
        l64Var.a(def.class, kre.a);
        l64Var.a(gef.class, qre.a);
        l64Var.a(ydf.class, fre.a);
        l64Var.a(k7f.class, jhe.a);
        l64Var.a(dif.class, v5e.a);
        l64Var.a(p7f.class, phe.a);
        l64Var.a(y9f.class, xle.a);
        l64Var.a(maf.class, ome.a);
        l64Var.a(jaf.class, ime.a);
        l64Var.a(daf.class, bme.a);
        l64Var.a(icf.class, poe.a);
        l64Var.a(mcf.class, uoe.a);
        l64Var.a(tcf.class, tpe.a);
        l64Var.a(qcf.class, mpe.a);
        l64Var.a(e7f.class, che.a);
        l64Var.a(ycf.class, zpe.a);
        l64Var.a(ddf.class, fqe.a);
        l64Var.a(gdf.class, lqe.a);
        l64Var.a(kdf.class, qqe.a);
        l64Var.a(udf.class, xqe.a);
        l64Var.a(qdf.class, bre.a);
        l64Var.a(fcf.class, rne.a);
        l64Var.a(o4f.class, cfe.a);
        l64Var.a(ybf.class, boe.a);
        l64Var.a(sbf.class, wne.a);
        l64Var.a(zbf.class, hoe.a);
        l64Var.a(kef.class, ure.a);
        l64Var.a(lgf.class, qve.a);
        l64Var.a(txe.class, p7e.a);
        l64Var.a(hxe.class, d7e.a);
        l64Var.a(bxe.class, x6e.a);
        l64Var.a(nxe.class, h7e.a);
        l64Var.a(cye.class, y7e.a);
        l64Var.a(yxe.class, u7e.a);
        l64Var.a(gye.class, b8e.a);
        l64Var.a(mye.class, e8e.a);
        l64Var.a(rye.class, k8e.a);
        l64Var.a(wye.class, q8e.a);
        l64Var.a(bze.class, x8e.a);
        l64Var.a(qxd.class, b5e.a);
        l64Var.a(cyd.class, k5e.a);
        l64Var.a(vxd.class, f5e.a);
        l64Var.a(e4f.class, tee.a);
        l64Var.a(m0f.class, sae.a);
        l64Var.a(fsd.class, lyd.a);
        l64Var.a(csd.class, qyd.a);
        l64Var.a(v1f.class, tbe.a);
        l64Var.a(xsd.class, vyd.a);
        l64Var.a(nsd.class, azd.a);
        l64Var.a(fud.class, f1e.a);
        l64Var.a(aud.class, l1e.a);
        l64Var.a(ltd.class, ezd.a);
        l64Var.a(dtd.class, kzd.a);
        l64Var.a(zvd.class, n2e.a);
        l64Var.a(svd.class, v2e.a);
        l64Var.a(rwd.class, p3e.a);
        l64Var.a(lwd.class, v3e.a);
        l64Var.a(nxd.class, s4e.a);
        l64Var.a(kxd.class, w4e.a);
        l64Var.a(ywd.class, y3e.a);
        l64Var.a(vwd.class, e4e.a);
        l64Var.a(gxd.class, k4e.a);
        l64Var.a(bxd.class, n4e.a);
        l64Var.a(mhf.class, qse.a);
        l64Var.a(ogf.class, yae.a);
        l64Var.a(chf.class, zge.a);
        l64Var.a(zgf.class, tge.a);
        l64Var.a(sgf.class, ede.a);
        l64Var.a(ihf.class, kse.a);
        l64Var.a(fhf.class, fse.a);
        l64Var.a(phf.class, vse.a);
        l64Var.a(wgf.class, kee.a);
        l64Var.a(aif.class, dwe.a);
        l64Var.a(yhf.class, hwe.a);
        l64Var.a(shf.class, xve.a);
        l64Var.a(sef.class, dte.a);
        l64Var.a(z3f.class, oee.a);
        l64Var.a(s4f.class, hfe.a);
        l64Var.a(uwe.class, a6e.a);
        l64Var.a(y2f.class, ude.a);
        l64Var.a(k4f.class, xee.a);
        l64Var.a(z1f.class, ace.a);
        l64Var.a(e1f.class, fbe.a);
        l64Var.a(l1f.class, jbe.a);
        l64Var.a(b1f.class, dbe.a);
        l64Var.a(r1f.class, pbe.a);
        l64Var.a(a7f.class, oge.a);
        l64Var.a(u6f.class, lge.a);
        l64Var.a(yrd.class, iyd.a);
        l64Var.a(cgf.class, oue.a);
        l64Var.a(igf.class, zue.a);
        l64Var.a(fgf.class, tue.a);
        l64Var.a(pwe.class, p5e.a);
        l64Var.a(pze.class, n9e.a);
        l64Var.a(kze.class, j9e.a);
        l64Var.a(gze.class, d9e.a);
        l64Var.a(s7f.class, eie.a);
        l64Var.a(e8f.class, rie.a);
        l64Var.a(y7f.class, lie.a);
        l64Var.a(wtd.class, s0e.a);
        l64Var.a(rtd.class, y0e.a);
        l64Var.a(u8f.class, lje.a);
        l64Var.a(i9f.class, dle.a);
        l64Var.a(y8f.class, rje.a);
        l64Var.a(d9f.class, wje.a);
        l64Var.a(dvd.class, p1e.a);
        l64Var.a(yud.class, u1e.a);
        l64Var.a(cff.class, ote.a);
        l64Var.a(xef.class, ite.a);
        l64Var.a(xff.class, aue.a);
        l64Var.a(agf.class, kue.a);
        l64Var.a(qaf.class, ume.a);
        l64Var.a(nbf.class, mne.a);
        l64Var.a(waf.class, ane.a);
        l64Var.a(jbf.class, hne.a);
        l64Var.a(gwd.class, d3e.a);
        l64Var.a(ewd.class, j3e.a);
        l64Var.a(c3f.class, zde.a);
        l64Var.a(j2f.class, lde.a);
        l64Var.a(k9f.class, ile.a);
        l64Var.a(u9f.class, tle.a);
        l64Var.a(o9f.class, mle.a);
        l64Var.a(pvd.class, d2e.a);
        l64Var.a(hvd.class, h2e.a);
    }

    @Override // rd2
    public final CharacterStyle f0(yd2 yd2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // ia7
    public final boolean g0(p97 p97Var) {
        return false;
    }

    @Override // rd2
    public final void g1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        byte b2 = this.a;
    }

    @Override // w79
    public final Object get() {
        gpe gpeVar = new gpe();
        HashMap hashMap = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            hed.f("Null flags");
            return null;
        }
        hashMap.put(fx8.a, new vb0(30000L, 86400000L, set));
        if (set == null) {
            hed.f("Null flags");
            return null;
        }
        hashMap.put(fx8.c, new vb0(1000L, 86400000L, set));
        if (set == null) {
            hed.f("Null flags");
            return null;
        }
        Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(y4a.b)));
        if (unmodifiableSet == null) {
            hed.f("Null flags");
            return null;
        }
        hashMap.put(fx8.b, new vb0(86400000L, 86400000L, unmodifiableSet));
        if (hashMap.keySet().size() >= fx8.values().length) {
            return new ub0(gpeVar, hashMap);
        }
        cub.b("Not all priorities have been configured");
        return null;
    }

    @Override // rd2
    public final boolean h0() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override // rd2
    public final void i0(fc7 fc7Var) {
        byte b2 = this.a;
    }

    @Override // r40
    public final int i1(int i, int i2, int i3) {
        return i / 2;
    }

    @Override // bb4
    public final void j0() {
        throw new UnsupportedOperationException();
    }

    @Override // rd2
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean j2(yd2 yd2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void k() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void k0(String str) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void l0(yd2 yd2Var, int i) {
        byte b2 = this.a;
    }

    @Override // e31
    public final void m(f31 f31Var, p21 p21Var, q21 q21Var, dx dxVar) {
        l1b l1bVar = new l1b(f31Var, f31.IN_OUT_OFFSET_Y, f31Var.getHeight());
        l1bVar.m.a(0.8f);
        l1bVar.m.b(400.0f);
        l1bVar.a(new mx0(q21Var, (byte) 2));
        l1bVar.b(new c31(dxVar, f31Var, (byte) 0));
        l1bVar.h();
        p21Var.run();
    }

    @Override // rd2
    public final void n0(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // du6
    public final boolean next() {
        return false;
    }

    @Override // rd2
    public final void o(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void o1(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        oh3 oh3Var = jo7.e;
        if (Log.isLoggable(oh3Var.b, 6)) {
            String str = oh3Var.c;
            Log.e("MobileVisionBase", str != null ? str.concat("Error preloading model resource") : "Error preloading model resource", exc);
        }
    }

    @Override // zhd
    public final al0 p(String str, kg0 kg0Var, EnumMap enumMap) {
        if (str.isEmpty()) {
            vi6.i("Found empty contents");
            return null;
        }
        if (kg0Var != kg0.d) {
            vi6.h(kg0Var, "Can only encode QR_CODE, but got ");
            return null;
        }
        h64 h64Var = h64.a;
        o74 valueOf = enumMap.containsKey(h64Var) ? o74.valueOf(enumMap.get(h64Var).toString()) : o74.b;
        h64 h64Var2 = h64.c;
        int parseInt = enumMap.containsKey(h64Var2) ? Integer.parseInt(enumMap.get(h64Var2).toString()) : 4;
        b01 b01Var = (b01) j64.b(str, valueOf, enumMap).f;
        if (b01Var == null) {
            cub.a();
            return null;
        }
        int i = b01Var.b;
        int i2 = b01Var.c;
        int i3 = parseInt << 1;
        int i4 = i + i3;
        int i5 = i3 + i2;
        int max = Math.max(0, i4);
        int max2 = Math.max(0, i5);
        int min = Math.min(max / i4, max2 / i5);
        int i6 = (max - (i * min)) / 2;
        int i7 = (max2 - (i2 * min)) / 2;
        al0 al0Var = new al0(max, max2);
        int i8 = 0;
        while (i8 < i2) {
            int i9 = i6;
            int i10 = 0;
            while (i10 < i) {
                if (b01Var.d(i10, i8) == 1) {
                    al0Var.d(i9, i7, min, min);
                }
                i10++;
                i9 += min;
            }
            i8++;
            i7 += min;
        }
        return al0Var;
    }

    @Override // rd2
    public final boolean p0(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void p1(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void p2(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean q1() {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void q2() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        byte b2 = this.a;
    }

    @Override // bb4
    public final wec r0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // rd2
    public final /* synthetic */ boolean r1(fc7 fc7Var) {
        byte b2 = this.a;
        return xr1.a(fc7Var);
    }

    @Override // rd2
    public final void r2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // q88
    public final Object s(Uri uri, ba3 ba3Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(ba3Var));
        try {
            if (!jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                throw p88.c("Steering manifest JSON should be an object at root");
            }
            iv5 iv5Var = new iv5(4);
            iv5 iv5Var2 = new iv5(4);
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
                    H3(jsonReader, iv5Var);
                } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    G3(jsonReader, iv5Var2);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            gk9 f2 = iv5Var.f();
            if (f2.isEmpty()) {
                throw p88.c("PATHWAY-PRIORITY field is missing");
            }
            beb bebVar = new beb(i, j, uri2, f2, iv5Var2.f());
            jsonReader.close();
            return bebVar;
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

    @Override // rd2
    public final void s0(yd2 yd2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean s1(yd2 yd2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void t() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void t1(yd2 yd2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // bb4
    public final void u0(v9a v9aVar) {
        throw new UnsupportedOperationException();
    }

    @Override // rd2
    public final boolean u2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final void v0(yd2 yd2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void v1(cc7 cc7Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        byte b2 = this.a;
        return false;
    }

    public final int v3(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // rd2
    public final String w(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final void w0() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void w2() {
        byte b2 = this.a;
    }

    @Override // rd2
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        byte b2 = this.a;
        return false;
    }

    @Override // rd2
    public final ryb x2() {
        byte b2 = this.a;
        return null;
    }

    @Override // rd2
    public final void y2(yd2 yd2Var) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void z(yd2 yd2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // rd2
    public final void z0(yd2 yd2Var, long j) {
        byte b2 = this.a;
    }

    public /* synthetic */ klf(byte b2) {
        this.a = b2;
    }

    private final void A3() {
    }

    private final void B3() {
    }

    private final void E3() {
    }

    private final void F() {
    }

    private final void F3() {
    }

    private final void I() {
    }

    private final void J2() {
    }

    private final void K2() {
    }

    private final void K3() {
    }

    private final void L3() {
    }

    private final void O1() {
    }

    private final void P1() {
    }

    private final void u() {
    }

    private final void v() {
    }

    @Override // e8a
    public final void finish() {
    }

    private final void A(yd2 yd2Var) {
    }

    private final void A2(yd2 yd2Var) {
    }

    private final void B2(yd2 yd2Var) {
    }

    private final void C2(yd2 yd2Var) {
    }

    private final void C3(int i) {
    }

    private final void D(yd2 yd2Var) {
    }

    private final void D2(yd2 yd2Var) {
    }

    private final void D3(int i) {
    }

    private final void E2(yd2 yd2Var) {
    }

    private final void F0(yd2 yd2Var) {
    }

    private final void H0(yd2 yd2Var) {
    }

    private final void H1(yd2 yd2Var) {
    }

    private final void H2(yd2 yd2Var) {
    }

    private final void I0(cc7 cc7Var) {
    }

    private final void I2(yd2 yd2Var) {
    }

    private final void I3(fc7 fc7Var) {
    }

    private final void J(yd2 yd2Var) {
    }

    private final void J3(fc7 fc7Var) {
    }

    private final void K0(cc7 cc7Var) {
    }

    private final void M0(yd2 yd2Var) {
    }

    private final void N0(yd2 yd2Var) {
    }

    private final void Q(yd2 yd2Var) {
    }

    private final void R2(String str) {
    }

    private final void S0(yd2 yd2Var) {
    }

    private final void S2(String str) {
    }

    private final void T0(yd2 yd2Var) {
    }

    private final void X2(yd2 yd2Var) {
    }

    private final void Y2(yd2 yd2Var) {
    }

    private final void b3(yd2 yd2Var) {
    }

    private final void c3(yd2 yd2Var) {
    }

    private final void d3(fc7 fc7Var) {
    }

    private final void e3(fc7 fc7Var) {
    }

    private final void f1(yd2 yd2Var) {
    }

    private final void f3(yd2 yd2Var) {
    }

    private final void g3(yd2 yd2Var) {
    }

    private final void h1(yd2 yd2Var) {
    }

    private final void j3(yd2 yd2Var) {
    }

    private final void k2(yd2 yd2Var) {
    }

    private final void k3(yd2 yd2Var) {
    }

    private final void l2(yd2 yd2Var) {
    }

    private final void m0(yd2 yd2Var) {
    }

    private final void o0(yd2 yd2Var) {
    }

    private final void x(yd2 yd2Var) {
    }

    private final void x1(yd2 yd2Var) {
    }

    private final void y(yd2 yd2Var) {
    }

    private final void y1(yd2 yd2Var) {
    }

    private final void z1(yd2 yd2Var) {
    }

    private final void z2(yd2 yd2Var) {
    }

    @Override // e8a
    public final void M(ii3 ii3Var) {
    }

    @Override // e8a
    public final void n(float f2) {
    }

    private final void M1(yd2 yd2Var, int i) {
    }

    private final void N1(yd2 yd2Var, int i) {
    }

    private final void O0(yd2 yd2Var, pr0 pr0Var) {
    }

    private final void P0(yd2 yd2Var, pr0 pr0Var) {
    }

    private final void R(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void T2(yd2 yd2Var, long j) {
    }

    private final void U2(yd2 yd2Var, long j) {
    }

    private final void W0(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void d1(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    private final void h3(yd2 yd2Var, n68 n68Var) {
    }

    private final void i3(yd2 yd2Var, n68 n68Var) {
    }

    private final void l(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void m1(yd2 yd2Var, int i) {
    }

    private final void m2(String str, String str2) {
    }

    private final void m3(yd2 yd2Var, boolean z) {
    }

    private final void n1(yd2 yd2Var, int i) {
    }

    private final void n2(String str, String str2) {
    }

    private final void o3(yd2 yd2Var, boolean z) {
    }

    private final void q(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void q3(yd2 yd2Var, boolean z) {
    }

    private final void s3(yd2 yd2Var, boolean z) {
    }

    private final void u1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    private final void w1(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // ia7
    public final void g(p97 p97Var, boolean z) {
    }

    private final void D0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void E0(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    private final void F2(yd2 yd2Var, float f2, float f3) {
    }

    private final void G2(yd2 yd2Var, float f2, float f3) {
    }

    private final void L2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void M2(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void R1(yd2 yd2Var, float f2, float f3) {
    }

    private final void T1(yd2 yd2Var, float f2, float f3) {
    }

    private final void Z2(yd2 yd2Var, float f2, float f3) {
    }

    private final void a3(yd2 yd2Var, float f2, float f3) {
    }

    private final void h(yd2 yd2Var, float f2, float f3) {
    }

    private final void j(yd2 yd2Var, float f2, float f3) {
    }

    private final void k1(yd2 yd2Var, int i, int i2) {
    }

    private final void l1(yd2 yd2Var, int i, int i2) {
    }

    private final void n3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void o2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void p3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void r3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void s2(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    private final void t3(yd2 yd2Var, boolean z, boolean z2) {
    }

    private final void I1(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void L1(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    private final void N2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void O2(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    private final void P2(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Q2(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    private final void Y1(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void Z1(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    private final void V2(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void W2(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void b2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void c2(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    private final void d2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void i2(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    private final void C0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void y0(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    private final void y3(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void z3(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
