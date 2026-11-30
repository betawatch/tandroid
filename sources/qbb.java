// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.text.Spanned;
import android.view.Surface;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qbb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0100 A[Catch: Exception -> 0x01b8, TryCatch #2 {Exception -> 0x01b8, blocks: (B:104:0x00ef, B:31:0x00f6, B:35:0x0100, B:37:0x0106, B:40:0x010c, B:42:0x0112, B:44:0x0124, B:46:0x012f, B:48:0x0143, B:53:0x015d, B:55:0x0167, B:61:0x0133, B:64:0x0174, B:95:0x0188, B:98:0x0185, B:69:0x0193, B:70:0x0195, B:80:0x01a8, B:76:0x019f, B:89:0x01b5, B:111:0x00dd, B:72:0x0196, B:84:0x019a, B:74:0x019c), top: B:103:0x00ef, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0182  */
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
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((rbb) this.b).requestLayout();
                return;
            case 1:
                scb scbVar = (scb) this.b;
                ni5 ni5Var = scbVar.c;
                if (ni5Var != null) {
                    ni5Var.f(true);
                    scbVar.c = null;
                }
                scbVar.b(false);
                return;
            case 2:
                qcb qcbVar = (qcb) this.b;
                if (qcbVar.w) {
                    qcbVar.F = true;
                    qcbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    qcbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    qcbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    qcbVar.invalidate();
                    return;
                }
                return;
            case 3:
                d51 d51Var = (d51) this.b;
                if (d51Var != null) {
                    d51Var.setLoading(false);
                    return;
                }
                return;
            case 4:
                ((rdb) ((s6a) this.b).n).fullScroll(lq7.N1);
                return;
            case 5:
                pfb pfbVar = (pfb) this.b;
                pfbVar.n0.onTouchEvent(hl.S());
                pfbVar.m0.F(hl.S());
                return;
            case 6:
                qfb qfbVar = (qfb) ((jv4) this.b).o0;
                qfbVar.u(true);
                qfbVar.B0.setCameraThumb(qfbVar.z());
                return;
            case 7:
                veb vebVar = (veb) this.b;
                qfb qfbVar2 = vebVar.c0;
                if (qfbVar2.R1 || qfbVar2.Q1 || qfbVar2.C0 == null || qfbVar2.g0 != 0 || qfbVar2.n1 == null) {
                    return;
                }
                String M0 = xd6.M0(vebVar.isFrontface() ? 2131744359 : 2131744358, null);
                ni5 ni5Var2 = qfbVar2.n1;
                ni5Var2.h = ni5.a(M0, ni5Var2.getTextPaint());
                qfbVar2.n1.u(M0);
                qfbVar2.n1.w();
                ef7.e1().edit().putInt("storysvddualhint", ef7.e1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 8:
                ((de0) this.b).setVisibility(8);
                return;
            case 9:
                jgb jgbVar = ((sfb) this.b).b;
                try {
                    xfb xfbVar = jgbVar.s;
                    if (xfbVar != null) {
                        if (jgbVar.b) {
                            hl.C2(xfbVar);
                        } else {
                            jgbVar.n.removeView(xfbVar);
                        }
                        jgbVar.s = null;
                        jgbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 10:
                ((xfb) this.b).y0.O(true);
                return;
            case 11:
                xib xibVar = (xib) this.b;
                int i4 = xibVar.a;
                xibVar.I = null;
                vib vibVar = xibVar.c;
                if (vibVar == null || vibVar.getEditField() == null || xibVar.c.getFieldText() == null) {
                    xibVar.s = false;
                    xibVar.w = true;
                    ecb ecbVar = xibVar.d;
                    if (ecbVar != null) {
                        ecbVar.invalidate();
                        return;
                    }
                    return;
                }
                if (xibVar.c.a()) {
                    xibVar.s = false;
                    ecb ecbVar2 = xibVar.d;
                    if (ecbVar2 != null) {
                        ecbVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = xibVar.c.getEditField().getSelectionStart();
                int selectionEnd = xibVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    xibVar.s = false;
                    ecb ecbVar3 = xibVar.d;
                    if (ecbVar3 != null) {
                        ecbVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = xibVar.c.getFieldText();
                boolean z3 = fieldText instanceof Spanned;
                yv3[] yv3VarArr = z3 ? (yv3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, yv3.class) : null;
                if (yv3VarArr == null || yv3VarArr.length <= 0 || !qia.E || !wec.h(i4).p()) {
                    hm[] hmVarArr = z3 ? (hm[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, hm.class) : null;
                    if ((hmVarArr == null || hmVarArr.length == 0) && selectionEnd < 52) {
                        xibVar.s = true;
                        xibVar.b();
                        xibVar.W = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = xibVar.K;
                        if (str == null || xibVar.J != 1 || !str.equals(substring) || xibVar.y || (arrayList = xibVar.x) == null || arrayList.isEmpty()) {
                            int i5 = xibVar.L + 1;
                            xibVar.L = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (xibVar.M == null || Math.abs(currentTimeMillis - xibVar.O) > 360) {
                                xibVar.O = currentTimeMillis;
                                G0 = hl.G0();
                            } else {
                                xibVar.O = currentTimeMillis;
                                G0 = xibVar.M;
                            }
                            String[] strArr = G0;
                            String[] strArr2 = xibVar.M;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                qu6.d0(i4).O(strArr, false);
                            }
                            xibVar.M = strArr;
                            Runnable runnable = xibVar.N;
                            if (runnable != null) {
                                hl.r(runnable);
                                xibVar.N = null;
                            }
                            xibVar.N = new lja((Object) xibVar, (Object) strArr, (Object) substring, i5, (byte) 6);
                            ArrayList arrayList3 = xibVar.x;
                            if (arrayList3 == null || arrayList3.isEmpty()) {
                                hl.e3(xibVar.N, 600L);
                            } else {
                                xibVar.N.run();
                            }
                        } else {
                            xibVar.w = false;
                            xibVar.b();
                            xibVar.d.setVisibility(0);
                            xibVar.a0 = hl.M(10.0f);
                            xibVar.d.invalidate();
                        }
                        ecb ecbVar4 = xibVar.d;
                        if (ecbVar4 != null) {
                            ecbVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    yv3 yv3Var = yv3VarArr[yv3VarArr.length - 1];
                    if (yv3Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(yv3Var);
                        int spanEnd = spanned.getSpanEnd(yv3Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            xibVar.s = true;
                            xibVar.b();
                            xibVar.W = yv3Var;
                            xibVar.c0 = null;
                            xibVar.b0 = null;
                            String str2 = xibVar.K;
                            if (str2 == null || xibVar.J != 2 || !str2.equals(substring2) || xibVar.y || (arrayList2 = xibVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = xibVar.L + 1;
                                xibVar.L = i6;
                                Runnable runnable2 = xibVar.N;
                                if (runnable2 != null) {
                                    hl.r(runnable2);
                                }
                                xibVar.N = new o69((Object) xibVar, (Object) substring2, i6, (byte) 22);
                                ArrayList arrayList4 = xibVar.x;
                                if (arrayList4 == null || arrayList4.isEmpty()) {
                                    hl.e3(xibVar.N, 600L);
                                } else {
                                    xibVar.N.run();
                                }
                            } else {
                                xibVar.w = false;
                                xibVar.b();
                                ecb ecbVar5 = xibVar.d;
                                if (ecbVar5 != null) {
                                    ecbVar5.setVisibility(0);
                                    xibVar.d.invalidate();
                                }
                            }
                            ecb ecbVar6 = xibVar.d;
                            if (ecbVar6 != null) {
                                ecbVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = xibVar.N;
                if (runnable3 != null) {
                    hl.r(runnable3);
                    xibVar.N = null;
                }
                xibVar.s = false;
                ecb ecbVar7 = xibVar.d;
                if (ecbVar7 != null) {
                    ecbVar7.invalidate();
                    return;
                }
                return;
            case 12:
                ikb ikbVar = (ikb) this.b;
                ikbVar.L = null;
                ikbVar.b();
                return;
            case 13:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 14:
                qlb qlbVar = (qlb) this.b;
                poa poaVar = qlbVar.V;
                if (poaVar == null || qlbVar.b0 == -1) {
                    return;
                }
                poaVar.a();
                return;
            case 15:
                aob aobVar = (aob) this.b;
                wz6 wz6Var = aobVar.b;
                int i7 = wec.t0;
                aobVar.c = i7;
                aobVar.d = hl.b1(ef7.s1(i7).X3, "auto_lastSelectedDialog", 0L);
                aobVar.e = false;
                aobVar.f = false;
                aobVar.g.clear();
                aobVar.h.b();
                aobVar.i.b();
                aobVar.j.b();
                aobVar.k.b();
                aobVar.l.b();
                try {
                    wz6Var.q0(null);
                    ((jz6) wz6Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 16:
                lq7.f(((znb) this.b).g.c).k(lq7.g2, 0);
                return;
            case 17:
                hl.F3(((ppb) this.b).s0);
                return;
            case 18:
                kqb kqbVar = (kqb) this.b;
                kqbVar.C.invalidate();
                kqbVar.R();
                return;
            case 19:
                ((kqb) ((iu3) this.b).c).R();
                return;
            case 20:
                ((nqb) this.b).a();
                return;
            case 21:
                yqb yqbVar = (yqb) this.b;
                yqbVar.P = true;
                yqbVar.M.onFirstFrameRendered();
                return;
            case 22:
                ArrayList arrayList5 = ((crb) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof fc2) {
                        ((fc2) arrayList5.get(i8)).m3(false, false);
                        ((fc2) arrayList5.get(i8)).o3(false, false, false);
                    }
                }
                return;
            case 23:
                Drawable drawable = (Drawable) this.b;
                xrb.d = null;
                xrb.O();
                if (!xrb.b) {
                    xrb.i(drawable);
                    xrb.g(drawable);
                }
                lq7.e().k(lq7.C4, new Object[0]);
                return;
            case 24:
                qub qubVar = (qub) this.b;
                qubVar.y = -1;
                while (true) {
                    fc2[] fc2VarArr = qubVar.n;
                    if (i3 >= fc2VarArr.length) {
                        return;
                    }
                    fc2 fc2Var = fc2VarArr[i3];
                    if (fc2Var != null) {
                        fc2Var.invalidate();
                    }
                    i3++;
                }
            case 25:
                xub xubVar = (xub) this.b;
                xubVar.K = null;
                xubVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(v43.f).start();
                return;
            case 26:
                awb awbVar = (awb) this.b;
                try {
                    int round = Math.round(((awbVar.h * awbVar.g.getInteger("sample-rate")) / awbVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(awbVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(awbVar.g, (Surface) null, (MediaCrypto) null, 0);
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
                                int readSampleData = awbVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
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
                                        ed4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, awbVar.f.getSampleTime(), 0);
                                    awbVar.f.advance();
                                    if (i9 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i9).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            ed4.g(e, z2);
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
                                                            if (i15 >= sArr.length || i14 >= awbVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                hl.d3(new o69((Object) awbVar, (Object) sArr, i15, (byte) 26));
                                                                i11 = i14;
                                                                sArr = sArr2;
                                                            }
                                                            if (i14 >= awbVar.d.length) {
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
                                    synchronized (awbVar.i) {
                                        if (!awbVar.j) {
                                            if (!z4 && i17 < awbVar.b) {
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
                            synchronized (awbVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        awbVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 27:
                cwb cwbVar = (cwb) this.b;
                fwb fwbVar = cwbVar.c;
                if (fwbVar != null) {
                    long j2 = fwbVar.a;
                    if (j2 > 0) {
                        cwbVar.e = j2;
                        cwbVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                ((fwb) this.b).c();
                return;
            default:
                i1c i1cVar = (i1c) this.b;
                ViewPropertyAnimator duration = i1cVar.animate().alpha(0.0f).setListener(new mqb(i1cVar, (byte) 3)).setDuration(300L);
                i1cVar.b = duration;
                duration.start();
                return;
        }
    }
}
