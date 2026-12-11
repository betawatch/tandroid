// default package

import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.view.Surface;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.Components.UndoView;
import org.webrtc.VideoFileRenderer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hub(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        ws2 ws2Var = (ws2) this.b;
        synchronized (((AtomicMarkableReference) ws2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) ws2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) ws2Var.h).getReference();
                ((AtomicMarkableReference) ws2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((gl7) ws2Var.a).i((String) ws2Var.c, str);
        }
    }

    private final void b() {
        hl4 hl4Var = (hl4) this.b;
        Map map = null;
        ((AtomicReference) hl4Var.c).set(null);
        synchronized (hl4Var) {
            if (((AtomicMarkableReference) hl4Var.b).isMarked()) {
                map = ((j36) ((AtomicMarkableReference) hl4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) hl4Var.b;
                atomicMarkableReference.set((j36) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            ws2 ws2Var = (ws2) hl4Var.d;
            ((gl7) ws2Var.a).h((String) ws2Var.c, map, hl4Var.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x031d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        short s;
        boolean z4;
        int i2 = -1;
        int i3 = 8;
        boolean z5 = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                xub xubVar = (xub) this.b;
                xubVar.C.invalidate();
                xubVar.R();
                return;
            case 1:
                ((xub) ((ew3) this.b).c).R();
                return;
            case 2:
                ((zub) this.b).a();
                return;
            case 3:
                kvb kvbVar = (kvb) this.b;
                kvbVar.P = true;
                kvbVar.M.onFirstFrameRendered();
                return;
            case 4:
                ArrayList arrayList = ((ovb) this.b).a;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((View) arrayList.get(i5)).setVisibility(8);
                    if (arrayList.get(i5) instanceof td2) {
                        ((td2) arrayList.get(i5)).n3(false, false);
                        ((td2) arrayList.get(i5)).p3(false, false, false);
                    }
                }
                return;
            case 5:
                Drawable drawable = (Drawable) this.b;
                jwb.d = null;
                jwb.O();
                if (!jwb.b) {
                    jwb.i(drawable);
                    jwb.g(drawable);
                }
                ru7.e().k(ru7.E4, new Object[0]);
                return;
            case 6:
                czb czbVar = (czb) this.b;
                czbVar.y = -1;
                while (true) {
                    td2[] td2VarArr = czbVar.n;
                    if (i4 >= td2VarArr.length) {
                        return;
                    }
                    td2 td2Var = td2VarArr[i4];
                    if (td2Var != null) {
                        td2Var.invalidate();
                    }
                    i4++;
                }
            case 7:
                jzb jzbVar = (jzb) this.b;
                jzbVar.K = null;
                jzbVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(r63.f).start();
                return;
            case 8:
                m0c m0cVar = (m0c) this.b;
                try {
                    int round = Math.round(((m0cVar.h * m0cVar.g.getInteger("sample-rate")) / m0cVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(m0cVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(m0cVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        int i6 = -1;
                        boolean z6 = false;
                        int i7 = 0;
                        int i8 = 0;
                        int i9 = 0;
                        short s2 = 0;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = m0cVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    i = i3;
                                    j = 2500;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        z3 = z5;
                                        z = z3;
                                        bufferInfo = bufferInfo2;
                                    } catch (Exception e) {
                                        e = e;
                                        z2 = z5;
                                        lf4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    i = i3;
                                    z3 = z6;
                                    j = 2500;
                                    z = z5;
                                    bufferInfo = bufferInfo2;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, m0cVar.f.getSampleTime(), 0);
                                    m0cVar.f.advance();
                                }
                            } else {
                                i = i3;
                                z3 = z6;
                                z = z5;
                                j = 2500;
                                bufferInfo = bufferInfo2;
                            }
                            if (i6 >= 0) {
                                try {
                                    createDecoderByType.getOutputBuffer(i6).position(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    z2 = z;
                                    lf4.g(e, z2);
                                    return;
                                }
                            }
                            i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (i6 != i2 && !z3) {
                                if (i6 >= 0) {
                                    ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i6);
                                    if (outputBuffer != null && bufferInfo.size > 0) {
                                        int i10 = i9;
                                        while (outputBuffer.remaining() > 0) {
                                            short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                            if (i10 >= round) {
                                                sArr[i7 - i8] = s2;
                                                int i11 = i7 + 1;
                                                int i12 = i11 - i8;
                                                if (i12 >= sArr.length || i11 >= m0cVar.b) {
                                                    short[] sArr2 = new short[sArr.length];
                                                    am.f3(new hz8((Object) m0cVar, (Object) sArr, i12, (byte) 29));
                                                    i8 = i11;
                                                    sArr = sArr2;
                                                }
                                                if (i11 >= m0cVar.d.length) {
                                                    i9 = 0;
                                                    s2 = 0;
                                                    i7 = i11;
                                                } else {
                                                    s = 0;
                                                    i7 = i11;
                                                    i10 = 0;
                                                }
                                            } else {
                                                s = s2;
                                            }
                                            s2 = s < s3 ? s3 : s;
                                            i10++;
                                            int i13 = i;
                                            if (outputBuffer.remaining() >= i13) {
                                                outputBuffer.position(outputBuffer.position() + i13);
                                                i = 8;
                                            } else {
                                                i9 = i10;
                                            }
                                        }
                                        i9 = i10;
                                    }
                                    createDecoderByType.releaseOutputBuffer(i6, false);
                                    if ((bufferInfo.flags & 4) != 0) {
                                        z6 = z;
                                        int i14 = i7;
                                        synchronized (m0cVar.i) {
                                            if (!m0cVar.j) {
                                                if (!z6 && i14 < m0cVar.b) {
                                                    i7 = i14;
                                                    z5 = z;
                                                    i2 = -1;
                                                    i3 = 8;
                                                }
                                            }
                                        }
                                    }
                                } else if (i6 == -3) {
                                    createDecoderByType.getOutputBuffers();
                                }
                                i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                i2 = -1;
                                i = 8;
                            }
                            z6 = z3;
                            int i142 = i7;
                            synchronized (m0cVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        m0cVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = z5;
                }
                break;
            case 9:
                o0c o0cVar = (o0c) this.b;
                r0c r0cVar = o0cVar.c;
                if (r0cVar != null) {
                    long j2 = r0cVar.a;
                    if (j2 > 0) {
                        o0cVar.e = j2;
                        o0cVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ((r0c) this.b).c();
                return;
            case 11:
                t5c t5cVar = (t5c) this.b;
                ViewPropertyAnimator duration = t5cVar.animate().alpha(0.0f).setListener(new ocb(t5cVar, (byte) 11)).setDuration(300L);
                t5cVar.b = duration;
                duration.start();
                return;
            case 12:
                j6c j6cVar = (j6c) this.b;
                xkc xkcVar = j6cVar.b;
                if (xkcVar != null) {
                    xkcVar.a(Long.valueOf(j6cVar.a.t));
                    return;
                }
                return;
            case 13:
                ((d7c) this.b).J.r.f();
                return;
            case 14:
                ((l7c) this.b).b.E0();
                return;
            case 15:
                r9c r9cVar = (r9c) ((z8a) this.b).c;
                if (r9cVar.i()) {
                    r9cVar.j();
                    return;
                }
                return;
            case 16:
                ((rac) this.b).i();
                return;
            case 17:
                ((gcc) this.b).c.setVisibility(8);
                return;
            case 18:
                ((it1) this.b).c.presentFragment(new sl9());
                return;
            case 19:
                hdc hdcVar = (hdc) this.b;
                li7 li7Var = hdcVar.n;
                String string = li7Var.a4.getString("translating_dialog_languages2", null);
                if (string != null) {
                    for (String str : string.split(";")) {
                        String[] split = str.split("=");
                        if (split.length >= 2) {
                            long parseLong = Long.parseLong(split[0]);
                            String[] split2 = split[1].split(">");
                            if (split2.length == 2) {
                                String str2 = split2[0];
                                String str3 = split2[1];
                                if (str3.length() <= 0 || str3.charAt(str3.length() - 1) != '!') {
                                    z4 = false;
                                } else {
                                    str3 = ku2.m(1, 0, str3);
                                    z4 = true;
                                }
                                if ("null".equals(str2)) {
                                    str2 = null;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if (str2 != null) {
                                    hdcVar.e.put(Long.valueOf(parseLong), str2);
                                    if (!hdcVar.w(str2)) {
                                        hdcVar.a.put(parseLong, Boolean.valueOf(!z4));
                                        hdcVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str3 != null) {
                                        hdcVar.d.put(Long.valueOf(parseLong), str3);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = li7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                hdcVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e4) {
                                lf4.g(e4, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 20:
                ((vdc) this.b).requestLayout();
                return;
            case 21:
                ((egc) this.b).f();
                return;
            case 22:
                fhc fhcVar = ((ghc) this.b).a;
                if (fhcVar != null) {
                    fhcVar.j();
                    return;
                }
                return;
            case 23:
                UndoView undoView = (UndoView) this.b;
                int i15 = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                ((lic) this.b).invalidateSelf();
                return;
            case 25:
                a();
                return;
            case 26:
                b();
                return;
            case 27:
                cj4 cj4Var = ((smc) this.b).b;
                if (cj4Var != null) {
                    cj4Var.b(false, true, false);
                    return;
                }
                return;
            case 28:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            default:
                ((gnc) this.b).c();
                return;
        }
    }
}
