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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ubb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ubb(Object obj, byte b) {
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
                xbb xbbVar = (xbb) this.b;
                ArrayList arrayList3 = xbbVar.c;
                if (arrayList3 != null) {
                    xbbVar.a.p1 = arrayList3;
                }
                xa8 xa8Var = xbbVar.a;
                long j2 = xbbVar.b;
                if (xa8Var.r1 == j2 && xa8Var.p1 == null) {
                    return;
                }
                xa8Var.r1 = j2;
                xa8Var.h1();
                xa8Var.f1();
                xa8Var.c1(true);
                TL_stories.PeerStories peerStories = xa8Var.z0.Q0;
                dbb dbbVar = xa8Var.I1;
                if (peerStories != null) {
                    dbbVar.U(peerStories, true);
                    return;
                }
                TL_stories.PeerStories x = dbbVar.x(j2);
                if (x == null) {
                    x = dbbVar.y(j2);
                    z3 = true;
                }
                dbbVar.U(x, z3);
                return;
            case 1:
                ((q96) this.b).e(true);
                return;
            case 2:
                ((ucb) this.b).requestLayout();
                return;
            case 3:
                vdb vdbVar = (vdb) this.b;
                lj5 lj5Var = vdbVar.c;
                if (lj5Var != null) {
                    lj5Var.f(true);
                    vdbVar.c = null;
                }
                vdbVar.b(false);
                return;
            case 4:
                tdb tdbVar = (tdb) this.b;
                if (tdbVar.w) {
                    tdbVar.F = true;
                    tdbVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    tdbVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    tdbVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    tdbVar.invalidate();
                    return;
                }
                return;
            case 5:
                o51 o51Var = (o51) this.b;
                if (o51Var != null) {
                    o51Var.setLoading(false);
                    return;
                }
                return;
            case 6:
                ((veb) ((v7a) this.b).n).fullScroll(nr7.N1);
                return;
            case 7:
                tgb tgbVar = (tgb) this.b;
                tgbVar.n0.onTouchEvent(gl.S());
                tgbVar.m0.W(gl.S());
                return;
            case 8:
                ugb ugbVar = (ugb) ((gw4) this.b).o0;
                ugbVar.u(true);
                ugbVar.B0.setCameraThumb(ugbVar.z());
                return;
            case 9:
                zfb zfbVar = (zfb) this.b;
                ugb ugbVar2 = zfbVar.c0;
                if (ugbVar2.R1 || ugbVar2.Q1 || ugbVar2.C0 == null || ugbVar2.g0 != 0 || ugbVar2.n1 == null) {
                    return;
                }
                String M0 = ve6.M0(zfbVar.isFrontface() ? 2131744359 : 2131744358, null);
                lj5 lj5Var2 = ugbVar2.n1;
                lj5Var2.h = lj5.a(M0, lj5Var2.getTextPaint());
                ugbVar2.n1.u(M0);
                ugbVar2.n1.w();
                fg7.e1().edit().putInt("storysvddualhint", fg7.e1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 10:
                ((ne0) this.b).setVisibility(8);
                return;
            case 11:
                nhb nhbVar = ((wgb) this.b).b;
                try {
                    bhb bhbVar = nhbVar.s;
                    if (bhbVar != null) {
                        if (nhbVar.b) {
                            gl.C2(bhbVar);
                        } else {
                            nhbVar.n.removeView(bhbVar);
                        }
                        nhbVar.s = null;
                        nhbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 12:
                ((bhb) this.b).y0.O(true);
                return;
            case 13:
                ckb ckbVar = (ckb) this.b;
                int i4 = ckbVar.a;
                ckbVar.I = null;
                akb akbVar = ckbVar.c;
                if (akbVar == null || akbVar.getEditField() == null || ckbVar.c.getFieldText() == null) {
                    ckbVar.s = false;
                    ckbVar.w = true;
                    hdb hdbVar = ckbVar.d;
                    if (hdbVar != null) {
                        hdbVar.invalidate();
                        return;
                    }
                    return;
                }
                if (ckbVar.c.a()) {
                    ckbVar.s = false;
                    hdb hdbVar2 = ckbVar.d;
                    if (hdbVar2 != null) {
                        hdbVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = ckbVar.c.getEditField().getSelectionStart();
                int selectionEnd = ckbVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    ckbVar.s = false;
                    hdb hdbVar3 = ckbVar.d;
                    if (hdbVar3 != null) {
                        hdbVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = ckbVar.c.getFieldText();
                boolean z4 = fieldText instanceof Spanned;
                ww3[] ww3VarArr = z4 ? (ww3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, ww3.class) : null;
                if (ww3VarArr == null || ww3VarArr.length <= 0 || !vja.E || !bgc.h(i4).p()) {
                    gm[] gmVarArr = z4 ? (gm[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, gm.class) : null;
                    if ((gmVarArr == null || gmVarArr.length == 0) && selectionEnd < 52) {
                        ckbVar.s = true;
                        ckbVar.b();
                        ckbVar.W = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = ckbVar.K;
                        if (str == null || ckbVar.J != 1 || !str.equals(substring) || ckbVar.y || (arrayList = ckbVar.x) == null || arrayList.isEmpty()) {
                            int i5 = ckbVar.L + 1;
                            ckbVar.L = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (ckbVar.M == null || Math.abs(currentTimeMillis - ckbVar.O) > 360) {
                                ckbVar.O = currentTimeMillis;
                                G0 = gl.G0();
                            } else {
                                ckbVar.O = currentTimeMillis;
                                G0 = ckbVar.M;
                            }
                            String[] strArr = G0;
                            String[] strArr2 = ckbVar.M;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                ov6.d0(i4).O(strArr, false);
                            }
                            ckbVar.M = strArr;
                            Runnable runnable = ckbVar.N;
                            if (runnable != null) {
                                gl.r(runnable);
                                ckbVar.N = null;
                            }
                            ckbVar.N = new qka((Object) ckbVar, (Object) strArr, (Object) substring, i5, (byte) 6);
                            ArrayList arrayList4 = ckbVar.x;
                            if (arrayList4 == null || arrayList4.isEmpty()) {
                                gl.e3(ckbVar.N, 600L);
                            } else {
                                ckbVar.N.run();
                            }
                        } else {
                            ckbVar.w = false;
                            ckbVar.b();
                            ckbVar.d.setVisibility(0);
                            ckbVar.a0 = gl.M(10.0f);
                            ckbVar.d.invalidate();
                        }
                        hdb hdbVar4 = ckbVar.d;
                        if (hdbVar4 != null) {
                            hdbVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    ww3 ww3Var = ww3VarArr[ww3VarArr.length - 1];
                    if (ww3Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(ww3Var);
                        int spanEnd = spanned.getSpanEnd(ww3Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            ckbVar.s = true;
                            ckbVar.b();
                            ckbVar.W = ww3Var;
                            ckbVar.c0 = null;
                            ckbVar.b0 = null;
                            String str2 = ckbVar.K;
                            if (str2 == null || ckbVar.J != 2 || !str2.equals(substring2) || ckbVar.y || (arrayList2 = ckbVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = ckbVar.L + 1;
                                ckbVar.L = i6;
                                Runnable runnable2 = ckbVar.N;
                                if (runnable2 != null) {
                                    gl.r(runnable2);
                                }
                                ckbVar.N = new q79((Object) ckbVar, (Object) substring2, i6, (byte) 22);
                                ArrayList arrayList5 = ckbVar.x;
                                if (arrayList5 == null || arrayList5.isEmpty()) {
                                    gl.e3(ckbVar.N, 600L);
                                } else {
                                    ckbVar.N.run();
                                }
                            } else {
                                ckbVar.w = false;
                                ckbVar.b();
                                hdb hdbVar5 = ckbVar.d;
                                if (hdbVar5 != null) {
                                    hdbVar5.setVisibility(0);
                                    ckbVar.d.invalidate();
                                }
                            }
                            hdb hdbVar6 = ckbVar.d;
                            if (hdbVar6 != null) {
                                hdbVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = ckbVar.N;
                if (runnable3 != null) {
                    gl.r(runnable3);
                    ckbVar.N = null;
                }
                ckbVar.s = false;
                hdb hdbVar7 = ckbVar.d;
                if (hdbVar7 != null) {
                    hdbVar7.invalidate();
                    return;
                }
                return;
            case 14:
                nlb nlbVar = (nlb) this.b;
                nlbVar.L = null;
                nlbVar.b();
                return;
            case 15:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 16:
                vmb vmbVar = (vmb) this.b;
                wpa wpaVar = vmbVar.V;
                if (wpaVar == null || vmbVar.b0 == -1) {
                    return;
                }
                wpaVar.a();
                return;
            case 17:
                gpb gpbVar = (gpb) this.b;
                v07 v07Var = gpbVar.b;
                int i7 = bgc.t0;
                gpbVar.c = i7;
                gpbVar.d = gl.b1(fg7.s1(i7).X3, "auto_lastSelectedDialog", 0L);
                gpbVar.e = false;
                gpbVar.f = false;
                gpbVar.g.clear();
                gpbVar.h.b();
                gpbVar.i.b();
                gpbVar.j.b();
                gpbVar.k.b();
                gpbVar.l.b();
                try {
                    v07Var.u0(null);
                    ((i07) v07Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 18:
                nr7.f(((fpb) this.b).g.c).k(nr7.g2, 0);
                return;
            case 19:
                gl.F3(((vqb) this.b).s0);
                return;
            case 20:
                qrb qrbVar = (qrb) this.b;
                qrbVar.C.invalidate();
                qrbVar.R();
                return;
            case 21:
                ((qrb) ((dv3) this.b).c).R();
                return;
            case 22:
                ((srb) this.b).a();
                return;
            case 23:
                dsb dsbVar = (dsb) this.b;
                dsbVar.P = true;
                dsbVar.M.onFirstFrameRendered();
                return;
            case 24:
                ArrayList arrayList6 = ((hsb) this.b).a;
                for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                    ((View) arrayList6.get(i8)).setVisibility(8);
                    if (arrayList6.get(i8) instanceof yc2) {
                        ((yc2) arrayList6.get(i8)).m3(false, false);
                        ((yc2) arrayList6.get(i8)).o3(false, false, false);
                    }
                }
                return;
            case 25:
                Drawable drawable = (Drawable) this.b;
                ctb.d = null;
                ctb.O();
                if (!ctb.b) {
                    ctb.i(drawable);
                    ctb.g(drawable);
                }
                nr7.e().k(nr7.C4, new Object[0]);
                return;
            case 26:
                vvb vvbVar = (vvb) this.b;
                vvbVar.y = -1;
                while (true) {
                    yc2[] yc2VarArr = vvbVar.n;
                    if (i3 >= yc2VarArr.length) {
                        return;
                    }
                    yc2 yc2Var = yc2VarArr[i3];
                    if (yc2Var != null) {
                        yc2Var.invalidate();
                    }
                    i3++;
                }
            case 27:
                cwb cwbVar = (cwb) this.b;
                cwbVar.K = null;
                cwbVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(q53.f).start();
                return;
            case 28:
                fxb fxbVar = (fxb) this.b;
                try {
                    int round = Math.round(((fxbVar.h * fxbVar.g.getInteger("sample-rate")) / fxbVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(fxbVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(fxbVar.g, (Surface) null, (MediaCrypto) null, 0);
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
                                int readSampleData = fxbVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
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
                                        ae4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, fxbVar.f.getSampleTime(), 0);
                                    fxbVar.f.advance();
                                    if (i9 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i9).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            ae4.g(e, z2);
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
                                                            if (i15 >= sArr.length || i14 >= fxbVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                gl.d3(new q79((Object) fxbVar, (Object) sArr, i15, (byte) 26));
                                                                i11 = i14;
                                                                sArr = sArr2;
                                                            }
                                                            if (i14 >= fxbVar.d.length) {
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
                                    synchronized (fxbVar.i) {
                                        if (!fxbVar.j) {
                                            if (!z5 && i17 < fxbVar.b) {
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
                            synchronized (fxbVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        fxbVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                hxb hxbVar = (hxb) this.b;
                lxb lxbVar = hxbVar.c;
                if (lxbVar != null) {
                    long j3 = lxbVar.a;
                    if (j3 > 0) {
                        hxbVar.e = j3;
                        hxbVar.l.q();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
