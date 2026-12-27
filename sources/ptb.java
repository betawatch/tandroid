// default package

import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.HandlerThread;
import android.text.Spanned;
import android.view.Surface;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ptb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ptb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String[] H0;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i2;
        short s;
        int i3 = 0;
        switch (this.a) {
            case 0:
                nub nubVar = (nub) ((j35) this.b).r0;
                nubVar.u(true);
                nubVar.E0.setCameraThumb(nubVar.z());
                return;
            case 1:
                stb stbVar = (stb) this.b;
                nub nubVar2 = stbVar.f0;
                if (nubVar2.U1 || nubVar2.T1 || nubVar2.F0 == null || nubVar2.j0 != 0 || nubVar2.q1 == null) {
                    return;
                }
                String M0 = oo6.M0(stbVar.isFrontface() ? 2131744163 : 2131744162, null);
                ls5 ls5Var = nubVar2.q1;
                ls5Var.h = ls5.a(M0, ls5Var.getTextPaint());
                nubVar2.q1.v(M0);
                nubVar2.q1.y();
                wp7.g1().edit().putInt("storysvddualhint", wp7.g1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 2:
                ((vg0) this.b).setVisibility(8);
                return;
            case 3:
                gvb gvbVar = ((pub) this.b).b;
                try {
                    uub uubVar = gvbVar.s;
                    if (uubVar != null) {
                        if (gvbVar.b) {
                            an.F2(uubVar);
                        } else {
                            gvbVar.n.removeView(uubVar);
                        }
                        gvbVar.s = null;
                        gvbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                ((uub) this.b).m0.O(true);
                return;
            case 5:
                vxb vxbVar = (vxb) this.b;
                int i4 = vxbVar.a;
                vxbVar.L = null;
                txb txbVar = vxbVar.c;
                if (txbVar == null || txbVar.getEditField() == null || vxbVar.c.getFieldText() == null) {
                    vxbVar.s = false;
                    vxbVar.w = true;
                    brb brbVar = vxbVar.d;
                    if (brbVar != null) {
                        brbVar.invalidate();
                        return;
                    }
                    return;
                }
                if (vxbVar.c.a()) {
                    vxbVar.s = false;
                    brb brbVar2 = vxbVar.d;
                    if (brbVar2 != null) {
                        brbVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = vxbVar.c.getEditField().getSelectionStart();
                int selectionEnd = vxbVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    vxbVar.s = false;
                    brb brbVar3 = vxbVar.d;
                    if (brbVar3 != null) {
                        brbVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = vxbVar.c.getFieldText();
                boolean z = fieldText instanceof Spanned;
                l24[] l24VarArr = z ? (l24[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, l24.class) : null;
                if (l24VarArr == null || l24VarArr.length <= 0 || !pwa.D || !aee.h(i4).p()) {
                    ao[] aoVarArr = z ? (ao[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, ao.class) : null;
                    if ((aoVarArr == null || aoVarArr.length == 0) && selectionEnd < 52) {
                        vxbVar.s = true;
                        vxbVar.b();
                        vxbVar.c0 = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = vxbVar.N;
                        if (str == null || vxbVar.M != 1 || !str.equals(substring) || vxbVar.y || (arrayList = vxbVar.x) == null || arrayList.isEmpty()) {
                            int i5 = vxbVar.O + 1;
                            vxbVar.O = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (vxbVar.P == null || Math.abs(currentTimeMillis - vxbVar.R) > 360) {
                                vxbVar.R = currentTimeMillis;
                                H0 = an.H0();
                            } else {
                                vxbVar.R = currentTimeMillis;
                                H0 = vxbVar.P;
                            }
                            String[] strArr = H0;
                            String[] strArr2 = vxbVar.P;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                c57.e0(i4).P(strArr, false);
                            }
                            vxbVar.P = strArr;
                            Runnable runnable = vxbVar.Q;
                            if (runnable != null) {
                                an.r(runnable);
                                vxbVar.Q = null;
                            }
                            vxbVar.Q = new iwa((Object) vxbVar, (Object) strArr, (Object) substring, i5, (byte) 10);
                            ArrayList arrayList3 = vxbVar.x;
                            if (arrayList3 == null || arrayList3.isEmpty()) {
                                an.i3(vxbVar.Q, 600L);
                            } else {
                                vxbVar.Q.run();
                            }
                        } else {
                            vxbVar.w = false;
                            vxbVar.b();
                            vxbVar.d.setVisibility(0);
                            vxbVar.d0 = an.M(10.0f);
                            vxbVar.d.invalidate();
                        }
                        brb brbVar4 = vxbVar.d;
                        if (brbVar4 != null) {
                            brbVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    l24 l24Var = l24VarArr[l24VarArr.length - 1];
                    if (l24Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(l24Var);
                        int spanEnd = spanned.getSpanEnd(l24Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            vxbVar.s = true;
                            vxbVar.b();
                            vxbVar.c0 = l24Var;
                            vxbVar.f0 = null;
                            vxbVar.e0 = null;
                            String str2 = vxbVar.N;
                            if (str2 == null || vxbVar.M != 2 || !str2.equals(substring2) || vxbVar.y || (arrayList2 = vxbVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = vxbVar.O + 1;
                                vxbVar.O = i6;
                                Runnable runnable2 = vxbVar.Q;
                                if (runnable2 != null) {
                                    an.r(runnable2);
                                }
                                vxbVar.Q = new q79((Object) vxbVar, (Object) substring2, i6, (byte) 27);
                                ArrayList arrayList4 = vxbVar.x;
                                if (arrayList4 == null || arrayList4.isEmpty()) {
                                    an.i3(vxbVar.Q, 600L);
                                } else {
                                    vxbVar.Q.run();
                                }
                            } else {
                                vxbVar.w = false;
                                vxbVar.b();
                                brb brbVar5 = vxbVar.d;
                                if (brbVar5 != null) {
                                    brbVar5.setVisibility(0);
                                    vxbVar.d.invalidate();
                                }
                            }
                            brb brbVar6 = vxbVar.d;
                            if (brbVar6 != null) {
                                brbVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = vxbVar.Q;
                if (runnable3 != null) {
                    an.r(runnable3);
                    vxbVar.Q = null;
                }
                vxbVar.s = false;
                brb brbVar7 = vxbVar.d;
                if (brbVar7 != null) {
                    brbVar7.invalidate();
                    return;
                }
                return;
            case 6:
                hzb hzbVar = (hzb) this.b;
                hzbVar.O = null;
                hzbVar.b();
                return;
            case 7:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 8:
                zjd zjdVar = (zjd) this.b;
                l2b l2bVar = zjdVar.Y;
                if (l2bVar == null || zjdVar.e0 == -1) {
                    return;
                }
                l2bVar.a();
                return;
            case 9:
                hmd hmdVar = (hmd) this.b;
                fa7 fa7Var = hmdVar.b;
                int i7 = aee.w0;
                hmdVar.c = i7;
                hmdVar.d = an.e1(wp7.w1(i7).c4, "auto_lastSelectedDialog", 0L);
                hmdVar.e = false;
                hmdVar.f = false;
                hmdVar.g.clear();
                hmdVar.h.b();
                hmdVar.i.b();
                hmdVar.j.b();
                hmdVar.k.b();
                hmdVar.l.b();
                try {
                    fa7Var.v0(null);
                    ((s97) fa7Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 10:
                q28.f(((gmd) this.b).g.c).k(q28.i2, 0);
                return;
            case 11:
                an.J3(((ynd) this.b).v0);
                return;
            case 12:
                tod todVar = (tod) this.b;
                todVar.C.invalidate();
                todVar.R();
                return;
            case 13:
                ((tod) ((k04) this.b).c).R();
                return;
            case 14:
                ((vod) this.b).a();
                return;
            case 15:
                hpd hpdVar = (hpd) this.b;
                hpdVar.S = true;
                hpdVar.P.onFirstFrameRendered();
                return;
            case 16:
                ArrayList arrayList5 = ((lpd) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof vf2) {
                        ((vf2) arrayList5.get(i8)).z3(false, false);
                        ((vf2) arrayList5.get(i8)).B3(false, false, false);
                    }
                }
                return;
            case 17:
                Drawable drawable = (Drawable) this.b;
                fqd.d = null;
                fqd.M();
                if (!fqd.b) {
                    fqd.i(drawable);
                    fqd.g(drawable);
                }
                q28.e().k(q28.I4, new Object[0]);
                return;
            case 18:
                ftd ftdVar = (ftd) this.b;
                ftdVar.H = -1;
                while (true) {
                    vf2[] vf2VarArr = ftdVar.r;
                    if (i3 >= vf2VarArr.length) {
                        return;
                    }
                    vf2 vf2Var = vf2VarArr[i3];
                    if (vf2Var != null) {
                        vf2Var.invalidate();
                    }
                    i3++;
                }
            case 19:
                mtd mtdVar = (mtd) this.b;
                mtdVar.N = null;
                mtdVar.L.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(c93.f).start();
                return;
            case 20:
                ((pud) this.b).b();
                return;
            case 21:
                tud tudVar = (tud) this.b;
                try {
                    int round = Math.round(((tudVar.h * tudVar.g.getInteger("sample-rate")) / tudVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(tudVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(tudVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        boolean z2 = false;
                        int i9 = 0;
                        int i10 = 0;
                        short s2 = 0;
                        int i11 = -1;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = tudVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    j = 2500;
                                    i2 = 8;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                    bufferInfo = bufferInfo2;
                                    z2 = true;
                                } else {
                                    j = 2500;
                                    i2 = 8;
                                    bufferInfo = bufferInfo2;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, tudVar.f.getSampleTime(), 0);
                                    tudVar.f.advance();
                                }
                            } else {
                                j = 2500;
                                bufferInfo = bufferInfo2;
                                i2 = 8;
                            }
                            if (i11 >= 0) {
                                createDecoderByType.getOutputBuffer(i11).position(0);
                            }
                            i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (true) {
                                if (i11 != -1 && !z2) {
                                    if (i11 >= 0) {
                                        ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i11);
                                        if (outputBuffer != null && bufferInfo.size > 0) {
                                            int i12 = i10;
                                            while (outputBuffer.remaining() > 0) {
                                                short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                                if (i12 >= round) {
                                                    sArr[i - i9] = s2;
                                                    int i13 = i + 1;
                                                    int i14 = i13 - i9;
                                                    if (i14 >= sArr.length || i13 >= tudVar.b) {
                                                        short[] sArr2 = new short[sArr.length];
                                                        an.h3(new ktd((Object) tudVar, (Object) sArr, i14, (byte) 1));
                                                        i9 = i13;
                                                        sArr = sArr2;
                                                    }
                                                    if (i13 >= tudVar.d.length) {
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
                                            z2 = true;
                                        }
                                    } else if (i11 == -3) {
                                        createDecoderByType.getOutputBuffers();
                                    }
                                    i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                    i2 = 8;
                                }
                            }
                            int i16 = i;
                            synchronized (tudVar.i) {
                                if (!tudVar.j) {
                                    i = (!z2 && i16 < tudVar.b) ? i16 : 0;
                                }
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        tudVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 22:
                vud vudVar = (vud) this.b;
                zud zudVar = vudVar.c;
                if (zudVar != null) {
                    long j2 = zudVar.a;
                    if (j2 > 0) {
                        vudVar.e = j2;
                        vudVar.l.w();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                b0e b0eVar = (b0e) this.b;
                ViewPropertyAnimator duration = b0eVar.animate().alpha(0.0f).setListener(new xbb(b0eVar, (byte) 16)).setDuration(300L);
                b0eVar.b = duration;
                duration.start();
                return;
            case 24:
                r0e r0eVar = (r0e) this.b;
                ege egeVar = r0eVar.b;
                if (egeVar != null) {
                    egeVar.a(Long.valueOf(r0eVar.a.u));
                    return;
                }
                return;
            case 25:
                ((l1e) this.b).J.r.f();
                return;
            case 26:
                ((t1e) this.b).b.L0();
                return;
            case 27:
                z3e z3eVar = (z3e) ((tya) this.b).c;
                if (z3eVar.i()) {
                    z3eVar.j();
                    return;
                }
                return;
            case 28:
                ((a5e) this.b).i();
                return;
            default:
                ((HandlerThread) this.b).quitSafely();
                return;
        }
    }
}
