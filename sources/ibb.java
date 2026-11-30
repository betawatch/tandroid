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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ibb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ibb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0114 A[Catch: Exception -> 0x01cc, TryCatch #2 {Exception -> 0x01cc, blocks: (B:109:0x0103, B:36:0x010a, B:40:0x0114, B:42:0x011a, B:45:0x0120, B:47:0x0126, B:49:0x0138, B:51:0x0143, B:53:0x0157, B:58:0x0171, B:60:0x017b, B:66:0x0147, B:69:0x0188, B:100:0x019c, B:103:0x0199, B:74:0x01a7, B:75:0x01a9, B:85:0x01bc, B:81:0x01b3, B:94:0x01c9, B:116:0x00f1, B:77:0x01aa, B:89:0x01ae, B:79:0x01b0), top: B:108:0x0103, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
                lbb lbbVar = (lbb) this.b;
                jh5 jh5Var = lbbVar.c;
                if (jh5Var != null) {
                    jh5Var.f(true);
                    lbbVar.c = null;
                }
                lbbVar.b(false);
                return;
            case 1:
                jbb jbbVar = (jbb) this.b;
                if (jbbVar.w) {
                    jbbVar.F = true;
                    jbbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    jbbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    jbbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    jbbVar.invalidate();
                    return;
                }
                return;
            case 2:
                d51 d51Var = (d51) this.b;
                if (d51Var != null) {
                    d51Var.setLoading(false);
                    return;
                }
                return;
            case 3:
                ((lcb) ((l5a) this.b).n).fullScroll(ep7.N1);
                return;
            case 4:
                ieb iebVar = (ieb) this.b;
                iebVar.h0.onTouchEvent(gl.S());
                iebVar.g0.E(gl.S());
                return;
            case 5:
                jeb jebVar = (jeb) ((wu4) this.b).m0;
                jebVar.u(true);
                jebVar.B0.setCameraThumb(jebVar.z());
                return;
            case 6:
                odb odbVar = (odb) this.b;
                jeb jebVar2 = odbVar.c0;
                if (jebVar2.R1 || jebVar2.Q1 || jebVar2.C0 == null || jebVar2.g0 != 0 || jebVar2.n1 == null) {
                    return;
                }
                String M0 = sc6.M0(odbVar.isFrontface() ? 2131744359 : 2131744358, null);
                jh5 jh5Var2 = jebVar2.n1;
                jh5Var2.h = jh5.a(M0, jh5Var2.getTextPaint());
                jebVar2.n1.u(M0);
                jebVar2.n1.w();
                ce7.e1().edit().putInt("storysvddualhint", ce7.e1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 7:
                ((de0) this.b).setVisibility(8);
                return;
            case 8:
                cfb cfbVar = ((leb) this.b).b;
                try {
                    qeb qebVar = cfbVar.s;
                    if (qebVar != null) {
                        if (cfbVar.b) {
                            gl.C2(qebVar);
                        } else {
                            cfbVar.n.removeView(qebVar);
                        }
                        cfbVar.s = null;
                        cfbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 9:
                ((qeb) this.b).s0.O(true);
                return;
            case 10:
                qhb qhbVar = (qhb) this.b;
                int i4 = qhbVar.a;
                qhbVar.I = null;
                ohb ohbVar = qhbVar.c;
                if (ohbVar == null || ohbVar.getEditField() == null || qhbVar.c.getFieldText() == null) {
                    qhbVar.s = false;
                    qhbVar.w = true;
                    wab wabVar = qhbVar.d;
                    if (wabVar != null) {
                        wabVar.invalidate();
                        return;
                    }
                    return;
                }
                if (qhbVar.c.a()) {
                    qhbVar.s = false;
                    wab wabVar2 = qhbVar.d;
                    if (wabVar2 != null) {
                        wabVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = qhbVar.c.getEditField().getSelectionStart();
                int selectionEnd = qhbVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    qhbVar.s = false;
                    wab wabVar3 = qhbVar.d;
                    if (wabVar3 != null) {
                        wabVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = qhbVar.c.getFieldText();
                boolean z3 = fieldText instanceof Spanned;
                vv3[] vv3VarArr = z3 ? (vv3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, vv3.class) : null;
                if (vv3VarArr == null || vv3VarArr.length <= 0 || !kha.E || !pdc.h(i4).p()) {
                    gm[] gmVarArr = z3 ? (gm[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, gm.class) : null;
                    if ((gmVarArr == null || gmVarArr.length == 0) && selectionEnd < 52) {
                        qhbVar.s = true;
                        qhbVar.b();
                        qhbVar.W = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = qhbVar.K;
                        if (str == null || qhbVar.J != 1 || !str.equals(substring) || qhbVar.y || (arrayList = qhbVar.x) == null || arrayList.isEmpty()) {
                            int i5 = qhbVar.L + 1;
                            qhbVar.L = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (qhbVar.M == null || Math.abs(currentTimeMillis - qhbVar.O) > 360) {
                                qhbVar.O = currentTimeMillis;
                                G0 = gl.G0();
                            } else {
                                qhbVar.O = currentTimeMillis;
                                G0 = qhbVar.M;
                            }
                            String[] strArr = G0;
                            String[] strArr2 = qhbVar.M;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                ot6.d0(i4).O(strArr, false);
                            }
                            qhbVar.M = strArr;
                            Runnable runnable = qhbVar.N;
                            if (runnable != null) {
                                gl.r(runnable);
                                qhbVar.N = null;
                            }
                            qhbVar.N = new fia((Object) qhbVar, (Object) strArr, (Object) substring, i5, (byte) 6);
                            ArrayList arrayList3 = qhbVar.x;
                            if (arrayList3 == null || arrayList3.isEmpty()) {
                                gl.e3(qhbVar.N, 600L);
                            } else {
                                qhbVar.N.run();
                            }
                        } else {
                            qhbVar.w = false;
                            qhbVar.b();
                            qhbVar.d.setVisibility(0);
                            qhbVar.a0 = gl.M(10.0f);
                            qhbVar.d.invalidate();
                        }
                        wab wabVar4 = qhbVar.d;
                        if (wabVar4 != null) {
                            wabVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    vv3 vv3Var = vv3VarArr[vv3VarArr.length - 1];
                    if (vv3Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(vv3Var);
                        int spanEnd = spanned.getSpanEnd(vv3Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            qhbVar.s = true;
                            qhbVar.b();
                            qhbVar.W = vv3Var;
                            qhbVar.c0 = null;
                            qhbVar.b0 = null;
                            String str2 = qhbVar.K;
                            if (str2 == null || qhbVar.J != 2 || !str2.equals(substring2) || qhbVar.y || (arrayList2 = qhbVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = qhbVar.L + 1;
                                qhbVar.L = i6;
                                Runnable runnable2 = qhbVar.N;
                                if (runnable2 != null) {
                                    gl.r(runnable2);
                                }
                                qhbVar.N = new i59((Object) qhbVar, (Object) substring2, i6, (byte) 22);
                                ArrayList arrayList4 = qhbVar.x;
                                if (arrayList4 == null || arrayList4.isEmpty()) {
                                    gl.e3(qhbVar.N, 600L);
                                } else {
                                    qhbVar.N.run();
                                }
                            } else {
                                qhbVar.w = false;
                                qhbVar.b();
                                wab wabVar5 = qhbVar.d;
                                if (wabVar5 != null) {
                                    wabVar5.setVisibility(0);
                                    qhbVar.d.invalidate();
                                }
                            }
                            wab wabVar6 = qhbVar.d;
                            if (wabVar6 != null) {
                                wabVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = qhbVar.N;
                if (runnable3 != null) {
                    gl.r(runnable3);
                    qhbVar.N = null;
                }
                qhbVar.s = false;
                wab wabVar7 = qhbVar.d;
                if (wabVar7 != null) {
                    wabVar7.invalidate();
                    return;
                }
                return;
            case 11:
                bjb bjbVar = (bjb) this.b;
                bjbVar.L = null;
                bjbVar.b();
                return;
            case 12:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 13:
                ikb ikbVar = (ikb) this.b;
                ina inaVar = ikbVar.V;
                if (inaVar == null || ikbVar.b0 == -1) {
                    return;
                }
                inaVar.a();
                return;
            case 14:
                smb smbVar = (smb) this.b;
                vy6 vy6Var = smbVar.b;
                int i7 = pdc.t0;
                smbVar.c = i7;
                smbVar.d = gl.b1(ce7.s1(i7).X3, "auto_lastSelectedDialog", 0L);
                smbVar.e = false;
                smbVar.f = false;
                smbVar.g.clear();
                smbVar.h.b();
                smbVar.i.b();
                smbVar.j.b();
                smbVar.k.b();
                smbVar.l.b();
                try {
                    vy6Var.t0(null);
                    ((iy6) vy6Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 15:
                ep7.f(((rmb) this.b).g.c).k(ep7.g2, 0);
                return;
            case 16:
                gl.F3(((hob) this.b).s0);
                return;
            case 17:
                cpb cpbVar = (cpb) this.b;
                cpbVar.C.invalidate();
                cpbVar.R();
                return;
            case 18:
                ((cpb) ((eu3) this.b).c).R();
                return;
            case 19:
                ((fpb) this.b).a();
                return;
            case 20:
                qpb qpbVar = (qpb) this.b;
                qpbVar.P = true;
                qpbVar.M.onFirstFrameRendered();
                return;
            case 21:
                ArrayList arrayList5 = ((upb) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof ec2) {
                        ((ec2) arrayList5.get(i8)).m3(false, false);
                        ((ec2) arrayList5.get(i8)).o3(false, false, false);
                    }
                }
                return;
            case 22:
                Drawable drawable = (Drawable) this.b;
                pqb.d = null;
                pqb.O();
                if (!pqb.b) {
                    pqb.i(drawable);
                    pqb.g(drawable);
                }
                ep7.e().k(ep7.C4, new Object[0]);
                return;
            case 23:
                itb itbVar = (itb) this.b;
                itbVar.y = -1;
                while (true) {
                    ec2[] ec2VarArr = itbVar.n;
                    if (i3 >= ec2VarArr.length) {
                        return;
                    }
                    ec2 ec2Var = ec2VarArr[i3];
                    if (ec2Var != null) {
                        ec2Var.invalidate();
                    }
                    i3++;
                }
            case 24:
                ptb ptbVar = (ptb) this.b;
                ptbVar.K = null;
                ptbVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                return;
            case 25:
                tub tubVar = (tub) this.b;
                try {
                    int round = Math.round(((tubVar.h * tubVar.g.getInteger("sample-rate")) / tubVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(tubVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(tubVar.g, (Surface) null, (MediaCrypto) null, 0);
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
                                int readSampleData = tubVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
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
                                        yc4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, tubVar.f.getSampleTime(), 0);
                                    tubVar.f.advance();
                                    if (i9 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i9).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            yc4.g(e, z2);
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
                                                            if (i15 >= sArr.length || i14 >= tubVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                gl.d3(new i59((Object) tubVar, (Object) sArr, i15, (byte) 26));
                                                                i11 = i14;
                                                                sArr = sArr2;
                                                            }
                                                            if (i14 >= tubVar.d.length) {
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
                                    synchronized (tubVar.i) {
                                        if (!tubVar.j) {
                                            if (!z4 && i17 < tubVar.b) {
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
                            synchronized (tubVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        tubVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 26:
                vub vubVar = (vub) this.b;
                yub yubVar = vubVar.c;
                if (yubVar != null) {
                    long j2 = yubVar.a;
                    if (j2 > 0) {
                        vubVar.e = j2;
                        vubVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ((yub) this.b).c();
                return;
            case 28:
                b0c b0cVar = (b0c) this.b;
                ViewPropertyAnimator duration = b0cVar.animate().alpha(0.0f).setListener(new epb(b0cVar, (byte) 3)).setDuration(300L);
                b0cVar.b = duration;
                duration.start();
                return;
            default:
                r0c r0cVar = (r0c) this.b;
                gfc gfcVar = r0cVar.b;
                if (gfcVar != null) {
                    gfcVar.a(Long.valueOf(r0cVar.a.t));
                    return;
                }
                return;
        }
    }
}
