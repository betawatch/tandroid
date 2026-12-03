// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.text.Spanned;
import android.view.Surface;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b6 A[Catch: Exception -> 0x0181, TryCatch #4 {Exception -> 0x0181, blocks: (B:14:0x007e, B:17:0x00b6, B:18:0x00bd, B:22:0x00c8, B:24:0x00ce, B:27:0x00d4, B:29:0x00da, B:31:0x00ec, B:33:0x00f7, B:35:0x010b, B:40:0x0125, B:42:0x012f, B:48:0x00fb, B:51:0x013c, B:56:0x015c, B:57:0x015e, B:67:0x0171, B:63:0x0168, B:77:0x017e, B:79:0x0150, B:82:0x014d, B:92:0x0088, B:59:0x015f, B:72:0x0163, B:61:0x0165), top: B:13:0x007e, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8 A[Catch: Exception -> 0x0181, TryCatch #4 {Exception -> 0x0181, blocks: (B:14:0x007e, B:17:0x00b6, B:18:0x00bd, B:22:0x00c8, B:24:0x00ce, B:27:0x00d4, B:29:0x00da, B:31:0x00ec, B:33:0x00f7, B:35:0x010b, B:40:0x0125, B:42:0x012f, B:48:0x00fb, B:51:0x013c, B:56:0x015c, B:57:0x015e, B:67:0x0171, B:63:0x0168, B:77:0x017e, B:79:0x0150, B:82:0x014d, B:92:0x0088, B:59:0x015f, B:72:0x0163, B:61:0x0165), top: B:13:0x007e, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        boolean z2;
        MediaCodec.BufferInfo bufferInfo;
        long j;
        int i;
        int i2;
        short s;
        int i3 = -1;
        boolean z3 = false;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((kcb) this.b).K();
                return;
            case 1:
                rcb rcbVar = (rcb) this.b;
                ArrayList arrayList3 = rcbVar.c;
                if (arrayList3 != null) {
                    rcbVar.a.t1 = arrayList3;
                }
                ob8 ob8Var = rcbVar.a;
                long j2 = rcbVar.b;
                if (ob8Var.v1 == j2 && ob8Var.t1 == null) {
                    return;
                }
                ob8Var.v1 = j2;
                ob8Var.j1();
                ob8Var.h1();
                ob8Var.e1(true);
                TL_stories.PeerStories peerStories = ob8Var.D0.Q0;
                xbb xbbVar = ob8Var.M1;
                if (peerStories != null) {
                    xbbVar.U(peerStories, true);
                    return;
                }
                TL_stories.PeerStories x = xbbVar.x(j2);
                if (x == null) {
                    x = xbbVar.y(j2);
                    z3 = true;
                }
                xbbVar.U(x, z3);
                return;
            case 2:
                ((la6) this.b).e(true);
                return;
            case 3:
                ((odb) this.b).requestLayout();
                return;
            case 4:
                peb pebVar = (peb) this.b;
                gk5 gk5Var = pebVar.c;
                if (gk5Var != null) {
                    gk5Var.f(true);
                    pebVar.c = null;
                }
                pebVar.b(false);
                return;
            case 5:
                neb nebVar = (neb) this.b;
                if (nebVar.w) {
                    nebVar.F = true;
                    nebVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    nebVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    nebVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    nebVar.invalidate();
                    return;
                }
                return;
            case 6:
                b61 b61Var = (b61) this.b;
                if (b61Var != null) {
                    b61Var.setLoading(false);
                    return;
                }
                return;
            case 7:
                ((pfb) ((l8a) this.b).n).fullScroll(es7.N1);
                return;
            case 8:
                nhb nhbVar = (nhb) this.b;
                nhbVar.r0.onTouchEvent(pl.S());
                nhbVar.q0.Y(pl.S());
                return;
            case 9:
                ohb ohbVar = (ohb) ((bx4) this.b).o0;
                ohbVar.u(true);
                ohbVar.B0.setCameraThumb(ohbVar.z());
                return;
            case 10:
                tgb tgbVar = (tgb) this.b;
                ohb ohbVar2 = tgbVar.c0;
                if (ohbVar2.R1 || ohbVar2.Q1 || ohbVar2.C0 == null || ohbVar2.g0 != 0 || ohbVar2.n1 == null) {
                    return;
                }
                String M0 = qf6.M0(tgbVar.isFrontface() ? 2131744351 : 2131744350, null);
                gk5 gk5Var2 = ohbVar2.n1;
                gk5Var2.h = gk5.a(M0, gk5Var2.getTextPaint());
                ohbVar2.n1.u(M0);
                ohbVar2.n1.w();
                ah7.e1().edit().putInt("storysvddualhint", ah7.e1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 11:
                ((bf0) this.b).setVisibility(8);
                return;
            case 12:
                hib hibVar = ((qhb) this.b).b;
                try {
                    vhb vhbVar = hibVar.s;
                    if (vhbVar != null) {
                        if (hibVar.b) {
                            pl.D2(vhbVar);
                        } else {
                            hibVar.n.removeView(vhbVar);
                        }
                        hibVar.s = null;
                        hibVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 13:
                ((vhb) this.b).C0.O(true);
                return;
            case 14:
                wkb wkbVar = (wkb) this.b;
                int i5 = wkbVar.a;
                wkbVar.I = null;
                ukb ukbVar = wkbVar.c;
                if (ukbVar == null || ukbVar.getEditField() == null || wkbVar.c.getFieldText() == null) {
                    wkbVar.s = false;
                    wkbVar.w = true;
                    beb bebVar = wkbVar.d;
                    if (bebVar != null) {
                        bebVar.invalidate();
                        return;
                    }
                    return;
                }
                if (wkbVar.c.a()) {
                    wkbVar.s = false;
                    beb bebVar2 = wkbVar.d;
                    if (bebVar2 != null) {
                        bebVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = wkbVar.c.getEditField().getSelectionStart();
                int selectionEnd = wkbVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    wkbVar.s = false;
                    beb bebVar3 = wkbVar.d;
                    if (bebVar3 != null) {
                        bebVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = wkbVar.c.getFieldText();
                boolean z4 = fieldText instanceof Spanned;
                qx3[] qx3VarArr = z4 ? (qx3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, qx3.class) : null;
                if (qx3VarArr == null || qx3VarArr.length <= 0 || !mka.D || !ygc.h(i5).p()) {
                    pm[] pmVarArr = z4 ? (pm[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, pm.class) : null;
                    if ((pmVarArr == null || pmVarArr.length == 0) && selectionEnd < 52) {
                        wkbVar.s = true;
                        wkbVar.b();
                        wkbVar.W = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = wkbVar.K;
                        if (str == null || wkbVar.J != 1 || !str.equals(substring) || wkbVar.y || (arrayList = wkbVar.x) == null || arrayList.isEmpty()) {
                            int i6 = wkbVar.L + 1;
                            wkbVar.L = i6;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (wkbVar.M == null || Math.abs(currentTimeMillis - wkbVar.O) > 360) {
                                wkbVar.O = currentTimeMillis;
                                G0 = pl.G0();
                            } else {
                                wkbVar.O = currentTimeMillis;
                                G0 = wkbVar.M;
                            }
                            String[] strArr = G0;
                            String[] strArr2 = wkbVar.M;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                iw6.d0(i5).O(strArr, false);
                            }
                            wkbVar.M = strArr;
                            Runnable runnable = wkbVar.N;
                            if (runnable != null) {
                                pl.r(runnable);
                                wkbVar.N = null;
                            }
                            wkbVar.N = new tka((Object) wkbVar, (Object) strArr, (Object) substring, i6, (byte) 7);
                            ArrayList arrayList4 = wkbVar.x;
                            if (arrayList4 == null || arrayList4.isEmpty()) {
                                pl.f3(wkbVar.N, 600L);
                            } else {
                                wkbVar.N.run();
                            }
                        } else {
                            wkbVar.w = false;
                            wkbVar.b();
                            wkbVar.d.setVisibility(0);
                            wkbVar.a0 = pl.M(10.0f);
                            wkbVar.d.invalidate();
                        }
                        beb bebVar4 = wkbVar.d;
                        if (bebVar4 != null) {
                            bebVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    qx3 qx3Var = qx3VarArr[qx3VarArr.length - 1];
                    if (qx3Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(qx3Var);
                        int spanEnd = spanned.getSpanEnd(qx3Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            wkbVar.s = true;
                            wkbVar.b();
                            wkbVar.W = qx3Var;
                            wkbVar.c0 = null;
                            wkbVar.b0 = null;
                            String str2 = wkbVar.K;
                            if (str2 == null || wkbVar.J != 2 || !str2.equals(substring2) || wkbVar.y || (arrayList2 = wkbVar.x) == null || arrayList2.isEmpty()) {
                                int i7 = wkbVar.L + 1;
                                wkbVar.L = i7;
                                Runnable runnable2 = wkbVar.N;
                                if (runnable2 != null) {
                                    pl.r(runnable2);
                                }
                                wkbVar.N = new q49((Object) wkbVar, (Object) substring2, i7, (byte) 23);
                                ArrayList arrayList5 = wkbVar.x;
                                if (arrayList5 == null || arrayList5.isEmpty()) {
                                    pl.f3(wkbVar.N, 600L);
                                } else {
                                    wkbVar.N.run();
                                }
                            } else {
                                wkbVar.w = false;
                                wkbVar.b();
                                beb bebVar5 = wkbVar.d;
                                if (bebVar5 != null) {
                                    bebVar5.setVisibility(0);
                                    wkbVar.d.invalidate();
                                }
                            }
                            beb bebVar6 = wkbVar.d;
                            if (bebVar6 != null) {
                                bebVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = wkbVar.N;
                if (runnable3 != null) {
                    pl.r(runnable3);
                    wkbVar.N = null;
                }
                wkbVar.s = false;
                beb bebVar7 = wkbVar.d;
                if (bebVar7 != null) {
                    bebVar7.invalidate();
                    return;
                }
                return;
            case 15:
                hmb hmbVar = (hmb) this.b;
                hmbVar.L = null;
                hmbVar.b();
                return;
            case 16:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 17:
                pnb pnbVar = (pnb) this.b;
                nqa nqaVar = pnbVar.V;
                if (nqaVar == null || pnbVar.b0 == -1) {
                    return;
                }
                nqaVar.a();
                return;
            case 18:
                bqb bqbVar = (bqb) this.b;
                p17 p17Var = bqbVar.b;
                int i8 = ygc.t0;
                bqbVar.c = i8;
                bqbVar.d = pl.c1(ah7.s1(i8).Z3, "auto_lastSelectedDialog", 0L);
                bqbVar.e = false;
                bqbVar.f = false;
                bqbVar.g.clear();
                bqbVar.h.b();
                bqbVar.i.b();
                bqbVar.j.b();
                bqbVar.k.b();
                bqbVar.l.b();
                try {
                    p17Var.v0(null);
                    ((c17) p17Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 19:
                es7.f(((aqb) this.b).g.c).k(es7.g2, 0);
                return;
            case 20:
                pl.G3(((qrb) this.b).s0);
                return;
            case 21:
                lsb lsbVar = (lsb) this.b;
                lsbVar.C.invalidate();
                lsbVar.R();
                return;
            case 22:
                ((lsb) ((xv3) this.b).c).R();
                return;
            case 23:
                ((nsb) this.b).a();
                return;
            case 24:
                ysb ysbVar = (ysb) this.b;
                ysbVar.P = true;
                ysbVar.M.onFirstFrameRendered();
                return;
            case 25:
                ArrayList arrayList6 = ((ctb) this.b).a;
                for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                    ((View) arrayList6.get(i9)).setVisibility(8);
                    if (arrayList6.get(i9) instanceof md2) {
                        ((md2) arrayList6.get(i9)).m3(false, false);
                        ((md2) arrayList6.get(i9)).o3(false, false, false);
                    }
                }
                return;
            case 26:
                Drawable drawable = (Drawable) this.b;
                wtb.d = null;
                wtb.O();
                if (!wtb.b) {
                    wtb.i(drawable);
                    wtb.g(drawable);
                }
                es7.e().k(es7.C4, new Object[0]);
                return;
            case 27:
                pwb pwbVar = (pwb) this.b;
                pwbVar.y = -1;
                while (true) {
                    md2[] md2VarArr = pwbVar.n;
                    if (i4 >= md2VarArr.length) {
                        return;
                    }
                    md2 md2Var = md2VarArr[i4];
                    if (md2Var != null) {
                        md2Var.invalidate();
                    }
                    i4++;
                }
            case 28:
                wwb wwbVar = (wwb) this.b;
                wwbVar.K = null;
                wwbVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(k63.f).start();
                return;
            default:
                zxb zxbVar = (zxb) this.b;
                try {
                    int round = Math.round(((zxbVar.h * zxbVar.g.getInteger("sample-rate")) / zxbVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(zxbVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(zxbVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        int i10 = -1;
                        boolean z5 = false;
                        int i11 = 0;
                        int i12 = 0;
                        int i13 = 0;
                        short s2 = 0;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int i14 = i10;
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = zxbVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    bufferInfo = bufferInfo2;
                                    j = 2500;
                                    z = true;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        i = i14;
                                        z2 = true;
                                    } catch (Exception e) {
                                        e = e;
                                        ve4.g(e, z);
                                        return;
                                    }
                                } else {
                                    z2 = z5;
                                    bufferInfo = bufferInfo2;
                                    j = 2500;
                                    z = true;
                                    i = i14;
                                    i2 = 8;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, zxbVar.f.getSampleTime(), 0);
                                    zxbVar.f.advance();
                                    if (i >= 0) {
                                        createDecoderByType.getOutputBuffer(i).position(0);
                                    }
                                    i10 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                    while (i10 != i3 && !z2) {
                                        if (i10 < 0) {
                                            ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i10);
                                            if (outputBuffer != null && bufferInfo.size > 0) {
                                                int i15 = i13;
                                                while (outputBuffer.remaining() > 0) {
                                                    short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                                    if (i15 >= round) {
                                                        sArr[i11 - i12] = s2;
                                                        int i16 = i11 + 1;
                                                        int i17 = i16 - i12;
                                                        if (i17 >= sArr.length || i16 >= zxbVar.b) {
                                                            short[] sArr2 = new short[sArr.length];
                                                            pl.e3(new q49((Object) zxbVar, (Object) sArr, i17, (byte) 27));
                                                            i12 = i16;
                                                            sArr = sArr2;
                                                        }
                                                        if (i16 >= zxbVar.d.length) {
                                                            i13 = 0;
                                                            s2 = 0;
                                                            i11 = i16;
                                                        } else {
                                                            s = 0;
                                                            i11 = i16;
                                                            i15 = 0;
                                                        }
                                                    } else {
                                                        s = s2;
                                                    }
                                                    s2 = s < s3 ? s3 : s;
                                                    i15++;
                                                    int i18 = i2;
                                                    if (outputBuffer.remaining() >= i18) {
                                                        outputBuffer.position(outputBuffer.position() + i18);
                                                        i2 = 8;
                                                    } else {
                                                        i13 = i15;
                                                    }
                                                }
                                                i13 = i15;
                                            }
                                            createDecoderByType.releaseOutputBuffer(i10, false);
                                            if ((bufferInfo.flags & 4) != 0) {
                                                z5 = z;
                                                int i19 = i11;
                                                synchronized (zxbVar.i) {
                                                    if (!zxbVar.j) {
                                                        if (!z5 && i19 < zxbVar.b) {
                                                            i11 = i19;
                                                            i3 = -1;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (i10 == -3) {
                                            createDecoderByType.getOutputBuffers();
                                        }
                                        i10 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                        i3 = -1;
                                        i2 = 8;
                                    }
                                    z5 = z2;
                                    int i192 = i11;
                                    synchronized (zxbVar.i) {
                                    }
                                }
                            } else {
                                z2 = z5;
                                bufferInfo = bufferInfo2;
                                j = 2500;
                                i = i14;
                                z = true;
                            }
                            i2 = 8;
                            if (i >= 0) {
                            }
                            i10 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (i10 != i3) {
                                if (i10 < 0) {
                                }
                                i10 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                i3 = -1;
                                i2 = 8;
                            }
                            z5 = z2;
                            int i1922 = i11;
                            synchronized (zxbVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        zxbVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
                break;
        }
    }
}
