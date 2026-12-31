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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ocb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ocb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0137 A[Catch: Exception -> 0x01ed, TryCatch #0 {Exception -> 0x01ed, blocks: (B:117:0x0125, B:43:0x012c, B:48:0x0137, B:50:0x013d, B:53:0x0143, B:55:0x0149, B:57:0x015b, B:59:0x0166, B:61:0x017a, B:66:0x0194, B:68:0x019e, B:74:0x016a, B:77:0x01ab, B:108:0x01bf, B:111:0x01bc, B:82:0x01c9, B:83:0x01cb, B:93:0x01dd, B:89:0x01d5, B:102:0x01ea, B:124:0x0115, B:85:0x01cc, B:97:0x01d0, B:87:0x01d2), top: B:116:0x0125, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
                ((qcb) ((x6a) this.b).n).fullScroll(ws7.N1);
                return;
            case 1:
                meb mebVar = (meb) this.b;
                mebVar.b0.onTouchEvent(pm.S());
                mebVar.a0.B(pm.S());
                return;
            case 2:
                neb nebVar = (neb) ((uw4) this.b).r0;
                nebVar.u(true);
                nebVar.E0.setCameraThumb(nebVar.z());
                return;
            case 3:
                tdb tdbVar = (tdb) this.b;
                neb nebVar2 = tdbVar.f0;
                if (nebVar2.U1 || nebVar2.T1 || nebVar2.F0 == null || nebVar2.j0 != 0 || nebVar2.q1 == null) {
                    return;
                }
                String M0 = rf6.M0(tdbVar.isFrontface() ? 2131744128 : 2131744127, null);
                wj5 wj5Var = nebVar2.q1;
                wj5Var.h = wj5.a(M0, wj5Var.getTextPaint());
                nebVar2.q1.v(M0);
                nebVar2.q1.y();
                gg7.g1().edit().putInt("storysvddualhint", gg7.g1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 4:
                ((wf0) this.b).setVisibility(8);
                return;
            case 5:
                efb efbVar = ((peb) this.b).b;
                try {
                    teb tebVar = efbVar.s;
                    if (tebVar != null) {
                        if (efbVar.b) {
                            pm.F2(tebVar);
                        } else {
                            efbVar.n.removeView(tebVar);
                        }
                        efbVar.s = null;
                        efbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 6:
                ((teb) this.b).m0.O(true);
                return;
            case 7:
                bib bibVar = (bib) this.b;
                int i4 = bibVar.a;
                bibVar.L = null;
                zhb zhbVar = bibVar.c;
                if (zhbVar == null || zhbVar.getEditField() == null || bibVar.c.getFieldText() == null) {
                    bibVar.s = false;
                    bibVar.w = true;
                    kna knaVar = bibVar.d;
                    if (knaVar != null) {
                        knaVar.invalidate();
                        return;
                    }
                    return;
                }
                if (bibVar.c.a()) {
                    bibVar.s = false;
                    kna knaVar2 = bibVar.d;
                    if (knaVar2 != null) {
                        knaVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = bibVar.c.getEditField().getSelectionStart();
                int selectionEnd = bibVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    bibVar.s = false;
                    kna knaVar3 = bibVar.d;
                    if (knaVar3 != null) {
                        knaVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = bibVar.c.getFieldText();
                boolean z3 = fieldText instanceof Spanned;
                tx3[] tx3VarArr = z3 ? (tx3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, tx3.class) : null;
                if (tx3VarArr == null || tx3VarArr.length <= 0 || !oia.D || !zhf.h(i4).p()) {
                    pn[] pnVarArr = z3 ? (pn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, pn.class) : null;
                    if ((pnVarArr == null || pnVarArr.length == 0) && selectionEnd < 52) {
                        bibVar.s = true;
                        bibVar.b();
                        bibVar.c0 = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = bibVar.N;
                        if (str == null || bibVar.M != 1 || !str.equals(substring) || bibVar.y || (arrayList = bibVar.x) == null || arrayList.isEmpty()) {
                            int i5 = bibVar.O + 1;
                            bibVar.O = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (bibVar.P == null || Math.abs(currentTimeMillis - bibVar.R) > 360) {
                                bibVar.R = currentTimeMillis;
                                H0 = pm.H0();
                            } else {
                                bibVar.R = currentTimeMillis;
                                H0 = bibVar.P;
                            }
                            String[] strArr = H0;
                            String[] strArr2 = bibVar.P;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                cw6.e0(i4).P(strArr, false);
                            }
                            bibVar.P = strArr;
                            Runnable runnable = bibVar.Q;
                            if (runnable != null) {
                                pm.r(runnable);
                                bibVar.Q = null;
                            }
                            bibVar.Q = new mga((Object) bibVar, (Object) strArr, (Object) substring, i5, (byte) 11);
                            ArrayList arrayList3 = bibVar.x;
                            if (arrayList3 == null || arrayList3.isEmpty()) {
                                pm.i3(bibVar.Q, 600L);
                            } else {
                                bibVar.Q.run();
                            }
                        } else {
                            bibVar.w = false;
                            bibVar.b();
                            bibVar.d.setVisibility(0);
                            bibVar.d0 = pm.M(10.0f);
                            bibVar.d.invalidate();
                        }
                        kna knaVar4 = bibVar.d;
                        if (knaVar4 != null) {
                            knaVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    tx3 tx3Var = tx3VarArr[tx3VarArr.length - 1];
                    if (tx3Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(tx3Var);
                        int spanEnd = spanned.getSpanEnd(tx3Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            bibVar.s = true;
                            bibVar.b();
                            bibVar.c0 = tx3Var;
                            bibVar.f0 = null;
                            bibVar.e0 = null;
                            String str2 = bibVar.N;
                            if (str2 == null || bibVar.M != 2 || !str2.equals(substring2) || bibVar.y || (arrayList2 = bibVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = bibVar.O + 1;
                                bibVar.O = i6;
                                Runnable runnable2 = bibVar.Q;
                                if (runnable2 != null) {
                                    pm.r(runnable2);
                                }
                                bibVar.Q = new lw8((Object) bibVar, (Object) substring2, i6, (byte) 25);
                                ArrayList arrayList4 = bibVar.x;
                                if (arrayList4 == null || arrayList4.isEmpty()) {
                                    pm.i3(bibVar.Q, 600L);
                                } else {
                                    bibVar.Q.run();
                                }
                            } else {
                                bibVar.w = false;
                                bibVar.b();
                                kna knaVar5 = bibVar.d;
                                if (knaVar5 != null) {
                                    knaVar5.setVisibility(0);
                                    bibVar.d.invalidate();
                                }
                            }
                            kna knaVar6 = bibVar.d;
                            if (knaVar6 != null) {
                                knaVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = bibVar.Q;
                if (runnable3 != null) {
                    pm.r(runnable3);
                    bibVar.Q = null;
                }
                bibVar.s = false;
                kna knaVar7 = bibVar.d;
                if (knaVar7 != null) {
                    knaVar7.invalidate();
                    return;
                }
                return;
            case 8:
                njb njbVar = (njb) this.b;
                njbVar.O = null;
                njbVar.b();
                return;
            case 9:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 10:
                zoe zoeVar = (zoe) this.b;
                ona onaVar = zoeVar.Y;
                if (onaVar == null || zoeVar.e0 == -1) {
                    return;
                }
                onaVar.a();
                return;
            case 11:
                bre breVar = (bre) this.b;
                f17 f17Var = breVar.b;
                int i7 = zhf.w0;
                breVar.c = i7;
                breVar.d = pm.e1(gg7.w1(i7).c4, "auto_lastSelectedDialog", 0L);
                breVar.e = false;
                breVar.f = false;
                breVar.g.clear();
                breVar.h.b();
                breVar.i.b();
                breVar.j.b();
                breVar.k.b();
                breVar.l.b();
                try {
                    f17Var.s0(null);
                    ((s07) f17Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 12:
                ws7.f(((bre) ((en7) this.b).h).c).k(ws7.i2, 0);
                return;
            case 13:
                pm.J3(((rse) this.b).v0);
                return;
            case 14:
                mte mteVar = (mte) this.b;
                mteVar.C.invalidate();
                mteVar.R();
                return;
            case 15:
                ((mte) ((uv3) this.b).c).R();
                return;
            case 16:
                ((ote) this.b).a();
                return;
            case 17:
                cue cueVar = (cue) this.b;
                cueVar.S = true;
                cueVar.P.onFirstFrameRendered();
                return;
            case 18:
                ArrayList arrayList5 = ((gue) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof hc2) {
                        ((hc2) arrayList5.get(i8)).B3(false, false);
                        ((hc2) arrayList5.get(i8)).D3(false, false, false);
                    }
                }
                return;
            case 19:
                Drawable drawable = (Drawable) this.b;
                ave.d = null;
                ave.M();
                if (!ave.b) {
                    ave.i(drawable);
                    ave.g(drawable);
                }
                ws7.e().k(ws7.I4, new Object[0]);
                return;
            case 20:
                pxe pxeVar = (pxe) this.b;
                pxeVar.H = -1;
                while (true) {
                    hc2[] hc2VarArr = pxeVar.r;
                    if (i3 >= hc2VarArr.length) {
                        return;
                    }
                    hc2 hc2Var = hc2VarArr[i3];
                    if (hc2Var != null) {
                        hc2Var.invalidate();
                    }
                    i3++;
                }
            case 21:
                vxe vxeVar = (vxe) this.b;
                vxeVar.N = null;
                vxeVar.L.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(t43.f).start();
                return;
            case 22:
                ((bze) this.b).b();
                return;
            case 23:
                gze gzeVar = (gze) this.b;
                try {
                    int round = Math.round(((gzeVar.h * gzeVar.g.getInteger("sample-rate")) / gzeVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(gzeVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(gzeVar.g, (Surface) null, (MediaCrypto) null, 0);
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
                                int readSampleData = gzeVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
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
                                        qe4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i2 = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, gzeVar.f.getSampleTime(), 0);
                                    gzeVar.f.advance();
                                    if (i11 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i11).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            qe4.g(e, z2);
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
                                                            if (i14 >= sArr.length || i13 >= gzeVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                pm.h3(new lw8((Object) gzeVar, (Object) sArr, i14, (byte) 29));
                                                                i9 = i13;
                                                                sArr = sArr2;
                                                            }
                                                            if (i13 >= gzeVar.d.length) {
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
                                    synchronized (gzeVar.i) {
                                        if (!gzeVar.j) {
                                            i = (!z4 && i16 < gzeVar.b) ? i16 : 0;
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
                            synchronized (gzeVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        gzeVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 24:
                ize izeVar = (ize) this.b;
                mze mzeVar = izeVar.c;
                if (mzeVar != null) {
                    long j2 = mzeVar.a;
                    if (j2 > 0) {
                        izeVar.e = j2;
                        izeVar.l.w();
                        return;
                    }
                    return;
                }
                return;
            case 25:
                k4f k4fVar = (k4f) this.b;
                ViewPropertyAnimator duration = k4fVar.animate().alpha(0.0f).setListener(new msa(k4fVar, (byte) 17)).setDuration(300L);
                k4fVar.b = duration;
                duration.start();
                return;
            case 26:
                c5f c5fVar = (c5f) this.b;
                yjf yjfVar = c5fVar.b;
                if (yjfVar != null) {
                    yjfVar.a(Long.valueOf(c5fVar.a.u));
                    return;
                }
                return;
            case 27:
                ((v5f) this.b).J.r.f();
                return;
            case 28:
                ((l6f) ((aa2) this.b).c).L0();
                return;
            default:
                z7f z7fVar = (z7f) ((gka) this.b).c;
                if (z7fVar.i()) {
                    z7fVar.j();
                    return;
                }
                return;
        }
    }
}
