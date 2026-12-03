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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ocb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ocb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d5 A[Catch: Exception -> 0x018d, TryCatch #0 {Exception -> 0x018d, blocks: (B:100:0x00c4, B:27:0x00cb, B:31:0x00d5, B:33:0x00db, B:36:0x00e1, B:38:0x00e7, B:40:0x00f9, B:42:0x0104, B:44:0x0118, B:49:0x0132, B:51:0x013c, B:57:0x0108, B:60:0x0149, B:91:0x015d, B:94:0x015a, B:65:0x0168, B:66:0x016a, B:76:0x017d, B:72:0x0174, B:85:0x018a, B:107:0x00b2, B:68:0x016b, B:80:0x016f, B:70:0x0171), top: B:99:0x00c4, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i;
        short s;
        int i2 = -1;
        boolean z3 = false;
        int i3 = 0;
        switch (this.a) {
            case 0:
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
            case 1:
                ((ka6) this.b).e(true);
                return;
            case 2:
                ((odb) this.b).requestLayout();
                return;
            case 3:
                peb pebVar = (peb) this.b;
                fk5 fk5Var = pebVar.c;
                if (fk5Var != null) {
                    fk5Var.f(true);
                    pebVar.c = null;
                }
                pebVar.b(false);
                return;
            case 4:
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
            case 5:
                a61 a61Var = (a61) this.b;
                if (a61Var != null) {
                    a61Var.setLoading(false);
                    return;
                }
                return;
            case 6:
                ((pfb) ((l8a) this.b).n).fullScroll(es7.N1);
                return;
            case 7:
                nhb nhbVar = (nhb) this.b;
                nhbVar.r0.onTouchEvent(ol.S());
                nhbVar.q0.Y(ol.S());
                return;
            case 8:
                ohb ohbVar = (ohb) ((ax4) this.b).o0;
                ohbVar.u(true);
                ohbVar.B0.setCameraThumb(ohbVar.z());
                return;
            case 9:
                tgb tgbVar = (tgb) this.b;
                ohb ohbVar2 = tgbVar.c0;
                if (ohbVar2.R1 || ohbVar2.Q1 || ohbVar2.C0 == null || ohbVar2.g0 != 0 || ohbVar2.n1 == null) {
                    return;
                }
                String M0 = pf6.M0(tgbVar.isFrontface() ? 2131744353 : 2131744352, null);
                fk5 fk5Var2 = ohbVar2.n1;
                fk5Var2.h = fk5.a(M0, fk5Var2.getTextPaint());
                ohbVar2.n1.u(M0);
                ohbVar2.n1.w();
                zg7.e1().edit().putInt("storysvddualhint", zg7.e1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 10:
                ((af0) this.b).setVisibility(8);
                return;
            case 11:
                hib hibVar = ((qhb) this.b).b;
                try {
                    vhb vhbVar = hibVar.s;
                    if (vhbVar != null) {
                        if (hibVar.b) {
                            ol.C2(vhbVar);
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
            case 12:
                ((vhb) this.b).C0.O(true);
                return;
            case 13:
                wkb wkbVar = (wkb) this.b;
                int i4 = wkbVar.a;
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
                px3[] px3VarArr = z4 ? (px3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, px3.class) : null;
                if (px3VarArr == null || px3VarArr.length <= 0 || !mka.D || !ygc.h(i4).p()) {
                    om[] omVarArr = z4 ? (om[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, om.class) : null;
                    if ((omVarArr == null || omVarArr.length == 0) && selectionEnd < 52) {
                        wkbVar.s = true;
                        wkbVar.b();
                        wkbVar.W = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = wkbVar.K;
                        if (str == null || wkbVar.J != 1 || !str.equals(substring) || wkbVar.y || (arrayList = wkbVar.x) == null || arrayList.isEmpty()) {
                            int i5 = wkbVar.L + 1;
                            wkbVar.L = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (wkbVar.M == null || Math.abs(currentTimeMillis - wkbVar.O) > 360) {
                                wkbVar.O = currentTimeMillis;
                                G0 = ol.G0();
                            } else {
                                wkbVar.O = currentTimeMillis;
                                G0 = wkbVar.M;
                            }
                            String[] strArr = G0;
                            String[] strArr2 = wkbVar.M;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                hw6.d0(i4).O(strArr, false);
                            }
                            wkbVar.M = strArr;
                            Runnable runnable = wkbVar.N;
                            if (runnable != null) {
                                ol.r(runnable);
                                wkbVar.N = null;
                            }
                            wkbVar.N = new tka((Object) wkbVar, (Object) strArr, (Object) substring, i5, (byte) 7);
                            ArrayList arrayList4 = wkbVar.x;
                            if (arrayList4 == null || arrayList4.isEmpty()) {
                                ol.e3(wkbVar.N, 600L);
                            } else {
                                wkbVar.N.run();
                            }
                        } else {
                            wkbVar.w = false;
                            wkbVar.b();
                            wkbVar.d.setVisibility(0);
                            wkbVar.a0 = ol.M(10.0f);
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
                    px3 px3Var = px3VarArr[px3VarArr.length - 1];
                    if (px3Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(px3Var);
                        int spanEnd = spanned.getSpanEnd(px3Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            wkbVar.s = true;
                            wkbVar.b();
                            wkbVar.W = px3Var;
                            wkbVar.c0 = null;
                            wkbVar.b0 = null;
                            String str2 = wkbVar.K;
                            if (str2 == null || wkbVar.J != 2 || !str2.equals(substring2) || wkbVar.y || (arrayList2 = wkbVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = wkbVar.L + 1;
                                wkbVar.L = i6;
                                Runnable runnable2 = wkbVar.N;
                                if (runnable2 != null) {
                                    ol.r(runnable2);
                                }
                                wkbVar.N = new q49((Object) wkbVar, (Object) substring2, i6, (byte) 23);
                                ArrayList arrayList5 = wkbVar.x;
                                if (arrayList5 == null || arrayList5.isEmpty()) {
                                    ol.e3(wkbVar.N, 600L);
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
                    ol.r(runnable3);
                    wkbVar.N = null;
                }
                wkbVar.s = false;
                beb bebVar7 = wkbVar.d;
                if (bebVar7 != null) {
                    bebVar7.invalidate();
                    return;
                }
                return;
            case 14:
                hmb hmbVar = (hmb) this.b;
                hmbVar.L = null;
                hmbVar.b();
                return;
            case 15:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 16:
                pnb pnbVar = (pnb) this.b;
                nqa nqaVar = pnbVar.V;
                if (nqaVar == null || pnbVar.b0 == -1) {
                    return;
                }
                nqaVar.a();
                return;
            case 17:
                bqb bqbVar = (bqb) this.b;
                o17 o17Var = bqbVar.b;
                int i7 = ygc.t0;
                bqbVar.c = i7;
                bqbVar.d = ol.b1(zg7.s1(i7).X3, "auto_lastSelectedDialog", 0L);
                bqbVar.e = false;
                bqbVar.f = false;
                bqbVar.g.clear();
                bqbVar.h.b();
                bqbVar.i.b();
                bqbVar.j.b();
                bqbVar.k.b();
                bqbVar.l.b();
                try {
                    o17Var.v0(null);
                    ((b17) o17Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 18:
                es7.f(((aqb) this.b).g.c).k(es7.g2, 0);
                return;
            case 19:
                ol.F3(((qrb) this.b).s0);
                return;
            case 20:
                lsb lsbVar = (lsb) this.b;
                lsbVar.C.invalidate();
                lsbVar.R();
                return;
            case 21:
                ((lsb) ((wv3) this.b).c).R();
                return;
            case 22:
                ((nsb) this.b).a();
                return;
            case 23:
                ysb ysbVar = (ysb) this.b;
                ysbVar.P = true;
                ysbVar.M.onFirstFrameRendered();
                return;
            case 24:
                ArrayList arrayList6 = ((ctb) this.b).a;
                for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                    ((View) arrayList6.get(i8)).setVisibility(8);
                    if (arrayList6.get(i8) instanceof ld2) {
                        ((ld2) arrayList6.get(i8)).m3(false, false);
                        ((ld2) arrayList6.get(i8)).o3(false, false, false);
                    }
                }
                return;
            case 25:
                Drawable drawable = (Drawable) this.b;
                xtb.d = null;
                xtb.O();
                if (!xtb.b) {
                    xtb.i(drawable);
                    xtb.g(drawable);
                }
                es7.e().k(es7.C4, new Object[0]);
                return;
            case 26:
                qwb qwbVar = (qwb) this.b;
                qwbVar.y = -1;
                while (true) {
                    ld2[] ld2VarArr = qwbVar.n;
                    if (i3 >= ld2VarArr.length) {
                        return;
                    }
                    ld2 ld2Var = ld2VarArr[i3];
                    if (ld2Var != null) {
                        ld2Var.invalidate();
                    }
                    i3++;
                }
            case 27:
                xwb xwbVar = (xwb) this.b;
                xwbVar.K = null;
                xwbVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                return;
            case 28:
                ayb aybVar = (ayb) this.b;
                try {
                    int round = Math.round(((aybVar.h * aybVar.g.getInteger("sample-rate")) / aybVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(aybVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(aybVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        int i9 = -1;
                        boolean z5 = false;
                        int i10 = 0;
                        int i11 = 0;
                        int i12 = 0;
                        short s2 = 0;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = aybVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    j = 2500;
                                    i = 8;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        bufferInfo = bufferInfo2;
                                        z5 = true;
                                    } catch (Exception e) {
                                        e = e;
                                        z2 = true;
                                        ve4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, aybVar.f.getSampleTime(), 0);
                                    aybVar.f.advance();
                                    if (i9 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i9).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            ve4.g(e, z2);
                                            return;
                                        }
                                    }
                                    i9 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                    while (true) {
                                        if (i9 != i2 && !z5) {
                                            if (i9 < 0) {
                                                ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i9);
                                                if (outputBuffer != null && bufferInfo.size > 0) {
                                                    int i13 = i12;
                                                    while (outputBuffer.remaining() > 0) {
                                                        short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                                        if (i13 >= round) {
                                                            sArr[i10 - i11] = s2;
                                                            int i14 = i10 + 1;
                                                            int i15 = i14 - i11;
                                                            if (i15 >= sArr.length || i14 >= aybVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                ol.d3(new q49((Object) aybVar, (Object) sArr, i15, (byte) 27));
                                                                i11 = i14;
                                                                sArr = sArr2;
                                                            }
                                                            if (i14 >= aybVar.d.length) {
                                                                i12 = 0;
                                                                s2 = 0;
                                                                i10 = i14;
                                                            } else {
                                                                s = 0;
                                                                i10 = i14;
                                                                i13 = 0;
                                                            }
                                                        } else {
                                                            s = s2;
                                                        }
                                                        s2 = s < s3 ? s3 : s;
                                                        i13++;
                                                        int i16 = i;
                                                        if (outputBuffer.remaining() >= i16) {
                                                            outputBuffer.position(outputBuffer.position() + i16);
                                                            i = 8;
                                                        } else {
                                                            i12 = i13;
                                                        }
                                                    }
                                                    i12 = i13;
                                                }
                                                createDecoderByType.releaseOutputBuffer(i9, false);
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    z5 = z;
                                                }
                                            } else if (i9 == -3) {
                                                createDecoderByType.getOutputBuffers();
                                            }
                                            i9 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                            i2 = -1;
                                            i = 8;
                                        }
                                    }
                                    int i17 = i10;
                                    synchronized (aybVar.i) {
                                        if (!aybVar.j) {
                                            if (!z5 && i17 < aybVar.b) {
                                                i10 = i17;
                                                i2 = -1;
                                            }
                                        }
                                    }
                                }
                            } else {
                                j = 2500;
                                bufferInfo = bufferInfo2;
                                i = 8;
                            }
                            z = true;
                            if (i9 >= 0) {
                            }
                            i9 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (true) {
                                if (i9 != i2) {
                                    if (i9 < 0) {
                                    }
                                    i9 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                    i2 = -1;
                                    i = 8;
                                }
                            }
                            int i172 = i10;
                            synchronized (aybVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        aybVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                cyb cybVar = (cyb) this.b;
                gyb gybVar = cybVar.c;
                if (gybVar != null) {
                    long j3 = gybVar.a;
                    if (j3 > 0) {
                        cybVar.e = j3;
                        cybVar.l.q();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
