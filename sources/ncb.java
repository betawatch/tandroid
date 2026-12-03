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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ncb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ncb(Object obj, byte b) {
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
                qcb qcbVar = (qcb) this.b;
                ArrayList arrayList3 = qcbVar.c;
                if (arrayList3 != null) {
                    qcbVar.a.t1 = arrayList3;
                }
                nb8 nb8Var = qcbVar.a;
                long j2 = qcbVar.b;
                if (nb8Var.v1 == j2 && nb8Var.t1 == null) {
                    return;
                }
                nb8Var.v1 = j2;
                nb8Var.j1();
                nb8Var.h1();
                nb8Var.e1(true);
                TL_stories.PeerStories peerStories = nb8Var.D0.Q0;
                wbb wbbVar = nb8Var.M1;
                if (peerStories != null) {
                    wbbVar.U(peerStories, true);
                    return;
                }
                TL_stories.PeerStories x = wbbVar.x(j2);
                if (x == null) {
                    x = wbbVar.y(j2);
                    z3 = true;
                }
                wbbVar.U(x, z3);
                return;
            case 1:
                ((ja6) this.b).e(true);
                return;
            case 2:
                ((ndb) this.b).requestLayout();
                return;
            case 3:
                oeb oebVar = (oeb) this.b;
                ek5 ek5Var = oebVar.c;
                if (ek5Var != null) {
                    ek5Var.f(true);
                    oebVar.c = null;
                }
                oebVar.b(false);
                return;
            case 4:
                meb mebVar = (meb) this.b;
                if (mebVar.w) {
                    mebVar.F = true;
                    mebVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    mebVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    mebVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    mebVar.invalidate();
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
                ((ofb) ((k8a) this.b).n).fullScroll(ds7.N1);
                return;
            case 7:
                mhb mhbVar = (mhb) this.b;
                mhbVar.r0.onTouchEvent(ol.S());
                mhbVar.q0.Y(ol.S());
                return;
            case 8:
                nhb nhbVar = (nhb) ((zw4) this.b).o0;
                nhbVar.u(true);
                nhbVar.B0.setCameraThumb(nhbVar.z());
                return;
            case 9:
                sgb sgbVar = (sgb) this.b;
                nhb nhbVar2 = sgbVar.c0;
                if (nhbVar2.R1 || nhbVar2.Q1 || nhbVar2.C0 == null || nhbVar2.g0 != 0 || nhbVar2.n1 == null) {
                    return;
                }
                String M0 = of6.M0(sgbVar.isFrontface() ? 2131744353 : 2131744352, null);
                ek5 ek5Var2 = nhbVar2.n1;
                ek5Var2.h = ek5.a(M0, ek5Var2.getTextPaint());
                nhbVar2.n1.u(M0);
                nhbVar2.n1.w();
                yg7.e1().edit().putInt("storysvddualhint", yg7.e1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 10:
                ((af0) this.b).setVisibility(8);
                return;
            case 11:
                gib gibVar = ((phb) this.b).b;
                try {
                    uhb uhbVar = gibVar.s;
                    if (uhbVar != null) {
                        if (gibVar.b) {
                            ol.C2(uhbVar);
                        } else {
                            gibVar.n.removeView(uhbVar);
                        }
                        gibVar.s = null;
                        gibVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 12:
                ((uhb) this.b).C0.O(true);
                return;
            case 13:
                vkb vkbVar = (vkb) this.b;
                int i4 = vkbVar.a;
                vkbVar.I = null;
                tkb tkbVar = vkbVar.c;
                if (tkbVar == null || tkbVar.getEditField() == null || vkbVar.c.getFieldText() == null) {
                    vkbVar.s = false;
                    vkbVar.w = true;
                    aeb aebVar = vkbVar.d;
                    if (aebVar != null) {
                        aebVar.invalidate();
                        return;
                    }
                    return;
                }
                if (vkbVar.c.a()) {
                    vkbVar.s = false;
                    aeb aebVar2 = vkbVar.d;
                    if (aebVar2 != null) {
                        aebVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = vkbVar.c.getEditField().getSelectionStart();
                int selectionEnd = vkbVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    vkbVar.s = false;
                    aeb aebVar3 = vkbVar.d;
                    if (aebVar3 != null) {
                        aebVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = vkbVar.c.getFieldText();
                boolean z4 = fieldText instanceof Spanned;
                px3[] px3VarArr = z4 ? (px3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, px3.class) : null;
                if (px3VarArr == null || px3VarArr.length <= 0 || !lka.D || !xgc.h(i4).p()) {
                    om[] omVarArr = z4 ? (om[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, om.class) : null;
                    if ((omVarArr == null || omVarArr.length == 0) && selectionEnd < 52) {
                        vkbVar.s = true;
                        vkbVar.b();
                        vkbVar.W = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = vkbVar.K;
                        if (str == null || vkbVar.J != 1 || !str.equals(substring) || vkbVar.y || (arrayList = vkbVar.x) == null || arrayList.isEmpty()) {
                            int i5 = vkbVar.L + 1;
                            vkbVar.L = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (vkbVar.M == null || Math.abs(currentTimeMillis - vkbVar.O) > 360) {
                                vkbVar.O = currentTimeMillis;
                                G0 = ol.G0();
                            } else {
                                vkbVar.O = currentTimeMillis;
                                G0 = vkbVar.M;
                            }
                            String[] strArr = G0;
                            String[] strArr2 = vkbVar.M;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                gw6.d0(i4).O(strArr, false);
                            }
                            vkbVar.M = strArr;
                            Runnable runnable = vkbVar.N;
                            if (runnable != null) {
                                ol.r(runnable);
                                vkbVar.N = null;
                            }
                            vkbVar.N = new ska((Object) vkbVar, (Object) strArr, (Object) substring, i5, (byte) 7);
                            ArrayList arrayList4 = vkbVar.x;
                            if (arrayList4 == null || arrayList4.isEmpty()) {
                                ol.e3(vkbVar.N, 600L);
                            } else {
                                vkbVar.N.run();
                            }
                        } else {
                            vkbVar.w = false;
                            vkbVar.b();
                            vkbVar.d.setVisibility(0);
                            vkbVar.a0 = ol.M(10.0f);
                            vkbVar.d.invalidate();
                        }
                        aeb aebVar4 = vkbVar.d;
                        if (aebVar4 != null) {
                            aebVar4.invalidate();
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
                            vkbVar.s = true;
                            vkbVar.b();
                            vkbVar.W = px3Var;
                            vkbVar.c0 = null;
                            vkbVar.b0 = null;
                            String str2 = vkbVar.K;
                            if (str2 == null || vkbVar.J != 2 || !str2.equals(substring2) || vkbVar.y || (arrayList2 = vkbVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = vkbVar.L + 1;
                                vkbVar.L = i6;
                                Runnable runnable2 = vkbVar.N;
                                if (runnable2 != null) {
                                    ol.r(runnable2);
                                }
                                vkbVar.N = new p49((Object) vkbVar, (Object) substring2, i6, (byte) 23);
                                ArrayList arrayList5 = vkbVar.x;
                                if (arrayList5 == null || arrayList5.isEmpty()) {
                                    ol.e3(vkbVar.N, 600L);
                                } else {
                                    vkbVar.N.run();
                                }
                            } else {
                                vkbVar.w = false;
                                vkbVar.b();
                                aeb aebVar5 = vkbVar.d;
                                if (aebVar5 != null) {
                                    aebVar5.setVisibility(0);
                                    vkbVar.d.invalidate();
                                }
                            }
                            aeb aebVar6 = vkbVar.d;
                            if (aebVar6 != null) {
                                aebVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = vkbVar.N;
                if (runnable3 != null) {
                    ol.r(runnable3);
                    vkbVar.N = null;
                }
                vkbVar.s = false;
                aeb aebVar7 = vkbVar.d;
                if (aebVar7 != null) {
                    aebVar7.invalidate();
                    return;
                }
                return;
            case 14:
                gmb gmbVar = (gmb) this.b;
                gmbVar.L = null;
                gmbVar.b();
                return;
            case 15:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 16:
                onb onbVar = (onb) this.b;
                mqa mqaVar = onbVar.V;
                if (mqaVar == null || onbVar.b0 == -1) {
                    return;
                }
                mqaVar.a();
                return;
            case 17:
                aqb aqbVar = (aqb) this.b;
                n17 n17Var = aqbVar.b;
                int i7 = xgc.t0;
                aqbVar.c = i7;
                aqbVar.d = ol.b1(yg7.s1(i7).X3, "auto_lastSelectedDialog", 0L);
                aqbVar.e = false;
                aqbVar.f = false;
                aqbVar.g.clear();
                aqbVar.h.b();
                aqbVar.i.b();
                aqbVar.j.b();
                aqbVar.k.b();
                aqbVar.l.b();
                try {
                    n17Var.v0(null);
                    ((a17) n17Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 18:
                ds7.f(((zpb) this.b).g.c).k(ds7.g2, 0);
                return;
            case 19:
                ol.F3(((prb) this.b).s0);
                return;
            case 20:
                ksb ksbVar = (ksb) this.b;
                ksbVar.C.invalidate();
                ksbVar.R();
                return;
            case 21:
                ((ksb) ((wv3) this.b).c).R();
                return;
            case 22:
                ((msb) this.b).a();
                return;
            case 23:
                xsb xsbVar = (xsb) this.b;
                xsbVar.P = true;
                xsbVar.M.onFirstFrameRendered();
                return;
            case 24:
                ArrayList arrayList6 = ((btb) this.b).a;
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
                wtb.d = null;
                wtb.O();
                if (!wtb.b) {
                    wtb.i(drawable);
                    wtb.g(drawable);
                }
                ds7.e().k(ds7.C4, new Object[0]);
                return;
            case 26:
                pwb pwbVar = (pwb) this.b;
                pwbVar.y = -1;
                while (true) {
                    ld2[] ld2VarArr = pwbVar.n;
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
                wwb wwbVar = (wwb) this.b;
                wwbVar.K = null;
                wwbVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                return;
            case 28:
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
                                int readSampleData = zxbVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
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
                                        ue4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, zxbVar.f.getSampleTime(), 0);
                                    zxbVar.f.advance();
                                    if (i9 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i9).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            ue4.g(e, z2);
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
                                                            if (i15 >= sArr.length || i14 >= zxbVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                ol.d3(new p49((Object) zxbVar, (Object) sArr, i15, (byte) 27));
                                                                i11 = i14;
                                                                sArr = sArr2;
                                                            }
                                                            if (i14 >= zxbVar.d.length) {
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
                                    synchronized (zxbVar.i) {
                                        if (!zxbVar.j) {
                                            if (!z5 && i17 < zxbVar.b) {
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
                            synchronized (zxbVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        zxbVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            default:
                byb bybVar = (byb) this.b;
                fyb fybVar = bybVar.c;
                if (fybVar != null) {
                    long j3 = fybVar.a;
                    if (j3 > 0) {
                        bybVar.e = j3;
                        bybVar.l.q();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
