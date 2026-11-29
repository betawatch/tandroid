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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bab(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dd A[Catch: Exception -> 0x0195, TryCatch #3 {Exception -> 0x0195, blocks: (B:102:0x00cc, B:29:0x00d3, B:33:0x00dd, B:35:0x00e3, B:38:0x00e9, B:40:0x00ef, B:42:0x0101, B:44:0x010c, B:46:0x0120, B:51:0x013a, B:53:0x0144, B:59:0x0110, B:62:0x0151, B:93:0x0165, B:96:0x0162, B:67:0x0170, B:68:0x0172, B:78:0x0185, B:74:0x017c, B:87:0x0192, B:109:0x00ba, B:70:0x0173, B:82:0x0177, B:72:0x0179), top: B:101:0x00cc, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String[] F0;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        boolean z2;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i;
        short s;
        int i2 = -1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((k86) this.b).e(true);
                return;
            case 1:
                ((rab) this.b).requestLayout();
                return;
            case 2:
                sbb sbbVar = (sbb) this.b;
                ei5 ei5Var = sbbVar.c;
                if (ei5Var != null) {
                    ei5Var.f(true);
                    sbbVar.c = null;
                }
                sbbVar.b(false);
                return;
            case 3:
                qbb qbbVar = (qbb) this.b;
                if (qbbVar.w) {
                    qbbVar.F = true;
                    qbbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    qbbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    qbbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    qbbVar.invalidate();
                    return;
                }
                return;
            case 4:
                c61 c61Var = (c61) this.b;
                if (c61Var != null) {
                    c61Var.setLoading(false);
                    return;
                }
                return;
            case 5:
                ((tcb) ((s5a) this.b).n).fullScroll(op7.N1);
                return;
            case 6:
                reb rebVar = (reb) this.b;
                rebVar.n0.onTouchEvent(hm.R());
                rebVar.m0.F(hm.R());
                return;
            case 7:
                seb sebVar = (seb) ((jv4) this.b).o0;
                sebVar.u(true);
                sebVar.B0.setCameraThumb(sebVar.z());
                return;
            case 8:
                xdb xdbVar = (xdb) this.b;
                seb sebVar2 = xdbVar.c0;
                if (sebVar2.R1 || sebVar2.Q1 || sebVar2.C0 == null || sebVar2.g0 != 0 || sebVar2.n1 == null) {
                    return;
                }
                String M0 = nd6.M0(xdbVar.isFrontface() ? 2131744335 : 2131744334, null);
                ei5 ei5Var2 = sebVar2.n1;
                ei5Var2.h = ei5.a(M0, ei5Var2.getTextPaint());
                sebVar2.n1.u(M0);
                sebVar2.n1.w();
                ye7.f1().edit().putInt("storysvddualhint", ye7.f1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 9:
                ((df0) this.b).setVisibility(8);
                return;
            case 10:
                lfb lfbVar = ((ueb) this.b).b;
                try {
                    zeb zebVar = lfbVar.s;
                    if (zebVar != null) {
                        if (lfbVar.b) {
                            hm.B2(zebVar);
                        } else {
                            lfbVar.n.removeView(zebVar);
                        }
                        lfbVar.s = null;
                        lfbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 11:
                ((zeb) this.b).y0.O(true);
                return;
            case 12:
                aib aibVar = (aib) this.b;
                int i4 = aibVar.a;
                aibVar.I = null;
                yhb yhbVar = aibVar.c;
                if (yhbVar == null || yhbVar.getEditField() == null || aibVar.c.getFieldText() == null) {
                    aibVar.s = false;
                    aibVar.w = true;
                    ebb ebbVar = aibVar.d;
                    if (ebbVar != null) {
                        ebbVar.invalidate();
                        return;
                    }
                    return;
                }
                if (aibVar.c.a()) {
                    aibVar.s = false;
                    ebb ebbVar2 = aibVar.d;
                    if (ebbVar2 != null) {
                        ebbVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = aibVar.c.getEditField().getSelectionStart();
                int selectionEnd = aibVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    aibVar.s = false;
                    ebb ebbVar3 = aibVar.d;
                    if (ebbVar3 != null) {
                        ebbVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = aibVar.c.getFieldText();
                boolean z3 = fieldText instanceof Spanned;
                rw3[] rw3VarArr = z3 ? (rw3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, rw3.class) : null;
                if (rw3VarArr == null || rw3VarArr.length <= 0 || !rha.E || !aec.h(i4).p()) {
                    hn[] hnVarArr = z3 ? (hn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, hn.class) : null;
                    if ((hnVarArr == null || hnVarArr.length == 0) && selectionEnd < 52) {
                        aibVar.s = true;
                        aibVar.b();
                        aibVar.W = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = aibVar.K;
                        if (str == null || aibVar.J != 1 || !str.equals(substring) || aibVar.y || (arrayList = aibVar.x) == null || arrayList.isEmpty()) {
                            int i5 = aibVar.L + 1;
                            aibVar.L = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (aibVar.M == null || Math.abs(currentTimeMillis - aibVar.O) > 360) {
                                aibVar.O = currentTimeMillis;
                                F0 = hm.F0();
                            } else {
                                aibVar.O = currentTimeMillis;
                                F0 = aibVar.M;
                            }
                            String[] strArr = F0;
                            String[] strArr2 = aibVar.M;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                iu6.d0(i4).O(strArr, false);
                            }
                            aibVar.M = strArr;
                            Runnable runnable = aibVar.N;
                            if (runnable != null) {
                                hm.r(runnable);
                                aibVar.N = null;
                            }
                            aibVar.N = new yha((Object) aibVar, (Object) strArr, (Object) substring, i5, (byte) 7);
                            ArrayList arrayList3 = aibVar.x;
                            if (arrayList3 == null || arrayList3.isEmpty()) {
                                hm.d3(aibVar.N, 600L);
                            } else {
                                aibVar.N.run();
                            }
                        } else {
                            aibVar.w = false;
                            aibVar.b();
                            aibVar.d.setVisibility(0);
                            aibVar.a0 = hm.L(10.0f);
                            aibVar.d.invalidate();
                        }
                        ebb ebbVar4 = aibVar.d;
                        if (ebbVar4 != null) {
                            ebbVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    rw3 rw3Var = rw3VarArr[rw3VarArr.length - 1];
                    if (rw3Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(rw3Var);
                        int spanEnd = spanned.getSpanEnd(rw3Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            aibVar.s = true;
                            aibVar.b();
                            aibVar.W = rw3Var;
                            aibVar.c0 = null;
                            aibVar.b0 = null;
                            String str2 = aibVar.K;
                            if (str2 == null || aibVar.J != 2 || !str2.equals(substring2) || aibVar.y || (arrayList2 = aibVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = aibVar.L + 1;
                                aibVar.L = i6;
                                Runnable runnable2 = aibVar.N;
                                if (runnable2 != null) {
                                    hm.r(runnable2);
                                }
                                aibVar.N = new p59((Object) aibVar, (Object) substring2, i6, (byte) 22);
                                ArrayList arrayList4 = aibVar.x;
                                if (arrayList4 == null || arrayList4.isEmpty()) {
                                    hm.d3(aibVar.N, 600L);
                                } else {
                                    aibVar.N.run();
                                }
                            } else {
                                aibVar.w = false;
                                aibVar.b();
                                ebb ebbVar5 = aibVar.d;
                                if (ebbVar5 != null) {
                                    ebbVar5.setVisibility(0);
                                    aibVar.d.invalidate();
                                }
                            }
                            ebb ebbVar6 = aibVar.d;
                            if (ebbVar6 != null) {
                                ebbVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = aibVar.N;
                if (runnable3 != null) {
                    hm.r(runnable3);
                    aibVar.N = null;
                }
                aibVar.s = false;
                ebb ebbVar7 = aibVar.d;
                if (ebbVar7 != null) {
                    ebbVar7.invalidate();
                    return;
                }
                return;
            case 13:
                ljb ljbVar = (ljb) this.b;
                ljbVar.L = null;
                ljbVar.b();
                return;
            case 14:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 15:
                tkb tkbVar = (tkb) this.b;
                rna rnaVar = tkbVar.V;
                if (rnaVar == null || tkbVar.b0 == -1) {
                    return;
                }
                rnaVar.a();
                return;
            case 16:
                enb enbVar = (enb) this.b;
                oz6 oz6Var = enbVar.b;
                int i7 = aec.t0;
                enbVar.c = i7;
                enbVar.d = hm.a1(ye7.t1(i7).X3, "auto_lastSelectedDialog", 0L);
                enbVar.e = false;
                enbVar.f = false;
                enbVar.g.clear();
                enbVar.h.b();
                enbVar.i.b();
                enbVar.j.b();
                enbVar.k.b();
                enbVar.l.b();
                try {
                    oz6Var.q0(null);
                    ((bz6) oz6Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 17:
                op7.f(((dnb) this.b).g.c).k(op7.g2, 0);
                return;
            case 18:
                hm.E3(((tob) this.b).s0);
                return;
            case 19:
                opb opbVar = (opb) this.b;
                opbVar.C.invalidate();
                opbVar.R();
                return;
            case 20:
                ((opb) ((dv3) this.b).c).R();
                return;
            case 21:
                ((qpb) this.b).a();
                return;
            case 22:
                bqb bqbVar = (bqb) this.b;
                bqbVar.P = true;
                bqbVar.M.onFirstFrameRendered();
                return;
            case 23:
                ArrayList arrayList5 = ((fqb) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof bd2) {
                        ((bd2) arrayList5.get(i8)).m3(false, false);
                        ((bd2) arrayList5.get(i8)).o3(false, false, false);
                    }
                }
                return;
            case 24:
                Drawable drawable = (Drawable) this.b;
                brb.d = null;
                brb.O();
                if (!brb.b) {
                    brb.i(drawable);
                    brb.g(drawable);
                }
                op7.e().k(op7.C4, new Object[0]);
                return;
            case 25:
                vtb vtbVar = (vtb) this.b;
                vtbVar.y = -1;
                while (true) {
                    bd2[] bd2VarArr = vtbVar.n;
                    if (i3 >= bd2VarArr.length) {
                        return;
                    }
                    bd2 bd2Var = bd2VarArr[i3];
                    if (bd2Var != null) {
                        bd2Var.invalidate();
                    }
                    i3++;
                }
            case 26:
                cub cubVar = (cub) this.b;
                cubVar.K = null;
                cubVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r53.f).start();
                return;
            case 27:
                fvb fvbVar = (fvb) this.b;
                try {
                    int round = Math.round(((fvbVar.h * fvbVar.g.getInteger("sample-rate")) / fvbVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(fvbVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(fvbVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        int i9 = -1;
                        boolean z4 = false;
                        int i10 = 0;
                        int i11 = 0;
                        int i12 = 0;
                        short s2 = 0;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = fvbVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    j = 2500;
                                    i = 8;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        bufferInfo = bufferInfo2;
                                        z4 = true;
                                    } catch (Exception e) {
                                        e = e;
                                        z2 = true;
                                        fd4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, fvbVar.f.getSampleTime(), 0);
                                    fvbVar.f.advance();
                                    if (i9 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i9).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            fd4.g(e, z2);
                                            return;
                                        }
                                    }
                                    i9 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                    while (true) {
                                        if (i9 != i2 && !z4) {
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
                                                            if (i15 >= sArr.length || i14 >= fvbVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                hm.c3(new p59((Object) fvbVar, (Object) sArr, i15, (byte) 26));
                                                                i11 = i14;
                                                                sArr = sArr2;
                                                            }
                                                            if (i14 >= fvbVar.d.length) {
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
                                                    z4 = z;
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
                                    synchronized (fvbVar.i) {
                                        if (!fvbVar.j) {
                                            if (!z4 && i17 < fvbVar.b) {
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
                            synchronized (fvbVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        fvbVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 28:
                hvb hvbVar = (hvb) this.b;
                kvb kvbVar = hvbVar.c;
                if (kvbVar != null) {
                    long j2 = kvbVar.a;
                    if (j2 > 0) {
                        hvbVar.e = j2;
                        hvbVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            default:
                ((kvb) this.b).c();
                return;
        }
    }
}
