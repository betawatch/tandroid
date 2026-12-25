// default package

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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tsb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tsb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0135 A[Catch: Exception -> 0x01eb, TryCatch #2 {Exception -> 0x01eb, blocks: (B:117:0x0123, B:43:0x012a, B:48:0x0135, B:50:0x013b, B:53:0x0141, B:55:0x0147, B:57:0x0159, B:59:0x0164, B:61:0x0178, B:66:0x0192, B:68:0x019c, B:74:0x0168, B:77:0x01a9, B:108:0x01bd, B:111:0x01ba, B:82:0x01c7, B:83:0x01c9, B:93:0x01db, B:89:0x01d3, B:102:0x01e8, B:124:0x0113, B:85:0x01ca, B:97:0x01ce, B:87:0x01d0), top: B:116:0x0123, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String[] H0;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        boolean z2;
        int i;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i2;
        short s;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((vsb) ((mka) this.b).n).fullScroll(v28.N1);
                return;
            case 1:
                tub tubVar = (tub) this.b;
                tubVar.b0.onTouchEvent(cn.S());
                tubVar.a0.u(cn.S());
                return;
            case 2:
                uub uubVar = (uub) ((n35) this.b).r0;
                uubVar.u(true);
                uubVar.E0.setCameraThumb(uubVar.z());
                return;
            case 3:
                ztb ztbVar = (ztb) this.b;
                uub uubVar2 = ztbVar.f0;
                if (uubVar2.U1 || uubVar2.T1 || uubVar2.F0 == null || uubVar2.j0 != 0 || uubVar2.q1 == null) {
                    return;
                }
                String M0 = uo6.M0(ztbVar.isFrontface() ? 2131744163 : 2131744162, null);
                ss5 ss5Var = uubVar2.q1;
                ss5Var.h = ss5.a(M0, ss5Var.getTextPaint());
                uubVar2.q1.v(M0);
                uubVar2.q1.y();
                cq7.g1().edit().putInt("storysvddualhint", cq7.g1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 4:
                ((yg0) this.b).setVisibility(8);
                return;
            case 5:
                nvb nvbVar = ((wub) this.b).b;
                try {
                    bvb bvbVar = nvbVar.s;
                    if (bvbVar != null) {
                        if (nvbVar.b) {
                            cn.F2(bvbVar);
                        } else {
                            nvbVar.n.removeView(bvbVar);
                        }
                        nvbVar.s = null;
                        nvbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 6:
                ((bvb) this.b).m0.O(true);
                return;
            case 7:
                cyb cybVar = (cyb) this.b;
                int i4 = cybVar.a;
                cybVar.L = null;
                ayb aybVar = cybVar.c;
                if (aybVar == null || aybVar.getEditField() == null || cybVar.c.getFieldText() == null) {
                    cybVar.s = false;
                    cybVar.w = true;
                    irb irbVar = cybVar.d;
                    if (irbVar != null) {
                        irbVar.invalidate();
                        return;
                    }
                    return;
                }
                if (cybVar.c.a()) {
                    cybVar.s = false;
                    irb irbVar2 = cybVar.d;
                    if (irbVar2 != null) {
                        irbVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = cybVar.c.getEditField().getSelectionStart();
                int selectionEnd = cybVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    cybVar.s = false;
                    irb irbVar3 = cybVar.d;
                    if (irbVar3 != null) {
                        irbVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = cybVar.c.getFieldText();
                boolean z3 = fieldText instanceof Spanned;
                p24[] p24VarArr = z3 ? (p24[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, p24.class) : null;
                if (p24VarArr == null || p24VarArr.length <= 0 || !xwa.D || !yuc.h(i4).p()) {
                    co[] coVarArr = z3 ? (co[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, co.class) : null;
                    if ((coVarArr == null || coVarArr.length == 0) && selectionEnd < 52) {
                        cybVar.s = true;
                        cybVar.b();
                        cybVar.c0 = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = cybVar.N;
                        if (str == null || cybVar.M != 1 || !str.equals(substring) || cybVar.y || (arrayList = cybVar.x) == null || arrayList.isEmpty()) {
                            int i5 = cybVar.O + 1;
                            cybVar.O = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (cybVar.P == null || Math.abs(currentTimeMillis - cybVar.R) > 360) {
                                cybVar.R = currentTimeMillis;
                                H0 = cn.H0();
                            } else {
                                cybVar.R = currentTimeMillis;
                                H0 = cybVar.P;
                            }
                            String[] strArr = H0;
                            String[] strArr2 = cybVar.P;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                i57.e0(i4).P(strArr, false);
                            }
                            cybVar.P = strArr;
                            Runnable runnable = cybVar.Q;
                            if (runnable != null) {
                                cn.r(runnable);
                                cybVar.Q = null;
                            }
                            cybVar.Q = new qwa((Object) cybVar, (Object) strArr, (Object) substring, i5, (byte) 10);
                            ArrayList arrayList3 = cybVar.x;
                            if (arrayList3 == null || arrayList3.isEmpty()) {
                                cn.h3(cybVar.Q, 600L);
                            } else {
                                cybVar.Q.run();
                            }
                        } else {
                            cybVar.w = false;
                            cybVar.b();
                            cybVar.d.setVisibility(0);
                            cybVar.d0 = cn.M(10.0f);
                            cybVar.d.invalidate();
                        }
                        irb irbVar4 = cybVar.d;
                        if (irbVar4 != null) {
                            irbVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    p24 p24Var = p24VarArr[p24VarArr.length - 1];
                    if (p24Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(p24Var);
                        int spanEnd = spanned.getSpanEnd(p24Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            cybVar.s = true;
                            cybVar.b();
                            cybVar.c0 = p24Var;
                            cybVar.f0 = null;
                            cybVar.e0 = null;
                            String str2 = cybVar.N;
                            if (str2 == null || cybVar.M != 2 || !str2.equals(substring2) || cybVar.y || (arrayList2 = cybVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = cybVar.O + 1;
                                cybVar.O = i6;
                                Runnable runnable2 = cybVar.Q;
                                if (runnable2 != null) {
                                    cn.r(runnable2);
                                }
                                cybVar.Q = new v79((Object) cybVar, (Object) substring2, i6, (byte) 25);
                                ArrayList arrayList4 = cybVar.x;
                                if (arrayList4 == null || arrayList4.isEmpty()) {
                                    cn.h3(cybVar.Q, 600L);
                                } else {
                                    cybVar.Q.run();
                                }
                            } else {
                                cybVar.w = false;
                                cybVar.b();
                                irb irbVar5 = cybVar.d;
                                if (irbVar5 != null) {
                                    irbVar5.setVisibility(0);
                                    cybVar.d.invalidate();
                                }
                            }
                            irb irbVar6 = cybVar.d;
                            if (irbVar6 != null) {
                                irbVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = cybVar.Q;
                if (runnable3 != null) {
                    cn.r(runnable3);
                    cybVar.Q = null;
                }
                cybVar.s = false;
                irb irbVar7 = cybVar.d;
                if (irbVar7 != null) {
                    irbVar7.invalidate();
                    return;
                }
                return;
            case 8:
                ozb ozbVar = (ozb) this.b;
                ozbVar.O = null;
                ozbVar.b();
                return;
            case 9:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 10:
                x0c x0cVar = (x0c) this.b;
                s2b s2bVar = x0cVar.Y;
                if (s2bVar == null || x0cVar.e0 == -1) {
                    return;
                }
                s2bVar.a();
                return;
            case 11:
                f3c f3cVar = (f3c) this.b;
                ma7 ma7Var = f3cVar.b;
                int i7 = yuc.w0;
                f3cVar.c = i7;
                f3cVar.d = cn.e1(cq7.w1(i7).c4, "auto_lastSelectedDialog", 0L);
                f3cVar.e = false;
                f3cVar.f = false;
                f3cVar.g.clear();
                f3cVar.h.b();
                f3cVar.i.b();
                f3cVar.j.b();
                f3cVar.k.b();
                f3cVar.l.b();
                try {
                    ma7Var.w0(null);
                    ((z97) ma7Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 12:
                v28.f(((e3c) this.b).g.c).k(v28.i2, 0);
                return;
            case 13:
                cn.I3(((w4c) this.b).v0);
                return;
            case 14:
                r5c r5cVar = (r5c) this.b;
                r5cVar.C.invalidate();
                r5cVar.R();
                return;
            case 15:
                ((r5c) ((o04) this.b).c).R();
                return;
            case 16:
                ((t5c) this.b).a();
                return;
            case 17:
                f6c f6cVar = (f6c) this.b;
                f6cVar.S = true;
                f6cVar.P.onFirstFrameRendered();
                return;
            case 18:
                ArrayList arrayList5 = ((j6c) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof dg2) {
                        ((dg2) arrayList5.get(i8)).y3(false, false);
                        ((dg2) arrayList5.get(i8)).A3(false, false, false);
                    }
                }
                return;
            case 19:
                Drawable drawable = (Drawable) this.b;
                d7c.d = null;
                d7c.M();
                if (!d7c.b) {
                    d7c.i(drawable);
                    d7c.g(drawable);
                }
                v28.e().k(v28.I4, new Object[0]);
                return;
            case 20:
                dac dacVar = (dac) this.b;
                dacVar.H = -1;
                while (true) {
                    dg2[] dg2VarArr = dacVar.r;
                    if (i3 >= dg2VarArr.length) {
                        return;
                    }
                    dg2 dg2Var = dg2VarArr[i3];
                    if (dg2Var != null) {
                        dg2Var.invalidate();
                    }
                    i3++;
                }
            case 21:
                jac jacVar = (jac) this.b;
                jacVar.N = null;
                jacVar.L.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(k93.f).start();
                return;
            case 22:
                ((nbc) this.b).b();
                return;
            case 23:
                rbc rbcVar = (rbc) this.b;
                try {
                    int round = Math.round(((rbcVar.h * rbcVar.g.getInteger("sample-rate")) / rbcVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(rbcVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(rbcVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        boolean z4 = false;
                        int i9 = 0;
                        int i10 = 0;
                        short s2 = 0;
                        int i11 = -1;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = rbcVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    j = 2500;
                                    i2 = 8;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        bufferInfo = bufferInfo2;
                                        z4 = true;
                                    } catch (Exception e) {
                                        e = e;
                                        z2 = true;
                                        rk4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i2 = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, rbcVar.f.getSampleTime(), 0);
                                    rbcVar.f.advance();
                                    if (i11 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i11).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            rk4.g(e, z2);
                                            return;
                                        }
                                    }
                                    i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                    while (true) {
                                        if (i11 != -1 && !z4) {
                                            if (i11 < 0) {
                                                ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i11);
                                                if (outputBuffer != null && bufferInfo.size > 0) {
                                                    int i12 = i10;
                                                    while (outputBuffer.remaining() > 0) {
                                                        short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                                        if (i12 >= round) {
                                                            sArr[i - i9] = s2;
                                                            int i13 = i + 1;
                                                            int i14 = i13 - i9;
                                                            if (i14 >= sArr.length || i13 >= rbcVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                cn.g3(new v79((Object) rbcVar, (Object) sArr, i14, (byte) 29));
                                                                i9 = i13;
                                                                sArr = sArr2;
                                                            }
                                                            if (i13 >= rbcVar.d.length) {
                                                                i10 = 0;
                                                                s2 = 0;
                                                                i = i13;
                                                            } else {
                                                                s = 0;
                                                                i = i13;
                                                                i12 = 0;
                                                            }
                                                        } else {
                                                            s = s2;
                                                        }
                                                        s2 = s < s3 ? s3 : s;
                                                        i12++;
                                                        int i15 = i2;
                                                        if (outputBuffer.remaining() >= i15) {
                                                            outputBuffer.position(outputBuffer.position() + i15);
                                                            i2 = 8;
                                                        } else {
                                                            i10 = i12;
                                                        }
                                                    }
                                                    i10 = i12;
                                                }
                                                createDecoderByType.releaseOutputBuffer(i11, false);
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    z4 = z;
                                                }
                                            } else if (i11 == -3) {
                                                createDecoderByType.getOutputBuffers();
                                            }
                                            i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                            i2 = 8;
                                        }
                                    }
                                    int i16 = i;
                                    synchronized (rbcVar.i) {
                                        if (!rbcVar.j) {
                                            i = (!z4 && i16 < rbcVar.b) ? i16 : 0;
                                        }
                                    }
                                }
                            } else {
                                j = 2500;
                                bufferInfo = bufferInfo2;
                                i2 = 8;
                            }
                            z = true;
                            if (i11 >= 0) {
                            }
                            i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (true) {
                                if (i11 != -1) {
                                    if (i11 < 0) {
                                    }
                                    i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                    i2 = 8;
                                }
                            }
                            int i162 = i;
                            synchronized (rbcVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        rbcVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 24:
                tbc tbcVar = (tbc) this.b;
                ybc ybcVar = tbcVar.c;
                if (ybcVar != null) {
                    long j2 = ybcVar.a;
                    if (j2 > 0) {
                        tbcVar.e = j2;
                        tbcVar.l.w();
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ahc ahcVar = (ahc) this.b;
                ViewPropertyAnimator duration = ahcVar.animate().alpha(0.0f).setListener(new rhb(ahcVar, (byte) 15)).setDuration(300L);
                ahcVar.b = duration;
                duration.start();
                return;
            case 26:
                qhc qhcVar = (qhc) this.b;
                cxc cxcVar = qhcVar.b;
                if (cxcVar != null) {
                    cxcVar.a(Long.valueOf(qhcVar.a.u));
                    return;
                }
                return;
            case 27:
                ((kic) this.b).J.r.f();
                return;
            case 28:
                ((sic) this.b).b.L0();
                return;
            default:
                ykc ykcVar = (ykc) ((kta) this.b).c;
                if (ykcVar.i()) {
                    ykcVar.j();
                    return;
                }
                return;
        }
    }
}
