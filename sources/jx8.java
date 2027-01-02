// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.function.IntSupplier;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProxyListActivity;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx8 implements vu7, te, pm0, b49, q79, vjf, mu3, wf9, xj3, gy9, ol9, uh0, dn0, zo5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jx8(pf3 pf3Var, z99 z99Var) {
        this.a = (byte) 8;
        this.b = pf3Var;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    public final void a(int i) {
        lf9 lf9Var = (lf9) this.b;
        lf9Var.c = i;
        lf9Var.e(i);
    }

    public final void b(Canvas canvas) {
        uq9 uq9Var = (uq9) this.b;
        Paint paint = uq9Var.N;
        RectF rectF = uq9Var.d;
        uq9Var.d(canvas);
        vq9 vq9Var = uq9Var.S;
        FrameLayout frameLayout = vq9Var.h;
        TextureView textureView = vq9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - vq9Var.X) * pm.M(12.0f);
        rectF.set(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight());
        canvas.clipRect(rectF);
        paint.setColor(-16777216);
        canvas.drawRoundRect(rectF, M, M, paint);
        if (textureView.isAvailable() && textureView.isAttachedToWindow()) {
            canvas.translate(textureView.getLeft(), textureView.getTop());
            canvas.concat(textureView.getMatrix());
            textureView.draw(canvas);
        }
        canvas.restore();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // wf9
    public final uv5 d(kg9 kg9Var) {
        return uv5.K((ch9) ((i88) this.b).b, kg9Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((RtpSender) this.b).lambda$dispose$8(j);
    }

    @Override // gy9
    public final void e(float f) {
        n57 n57Var = ((vj9) this.b).c0;
        if (n57Var == null) {
            return;
        }
        n57Var.b0 = f;
        MediaController.x().f0(n57Var, f);
    }

    @Override // q79
    public final boolean f(int i, View view) {
        v49 v49Var;
        w49 w49Var = (w49) this.b;
        ArrayList arrayList = w49Var.n;
        if (w49Var.f.d(i) != 0 || (v49Var = w49Var.J) == null) {
            return true;
        }
        v49Var.g(n57.G1(((lfc) arrayList.get(i)).peer_id), (lfc) arrayList.get(i));
        return true;
    }

    @Override // dn0
    public final int g(ave aveVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // mu3
    public final void i() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                zf9 zf9Var = (zf9) obj;
                kg9 kg9Var = zf9Var.d;
                em0 em0Var = zf9Var.f;
                if (em0Var != null) {
                    em0Var.s = true;
                    em0Var.r = kg9Var.u2;
                }
                if (em0Var != null) {
                    oic oicVar = em0Var.b;
                    if (oicVar instanceof ejc) {
                        ((ejc) oicVar).title = gqg.f(kg9Var.getText());
                    }
                }
                zh9 zh9Var = zf9Var.h;
                if (zh9Var != null && zf9Var.f != null) {
                    zh9Var.a.f4();
                    break;
                }
                break;
            case 17:
                ((hl9) obj).h();
                break;
            default:
                nl9 nl9Var = (nl9) obj;
                em0 em0Var2 = nl9Var.a;
                if (em0Var2 != null) {
                    em0Var2.s = true;
                    em0Var2.r = nl9Var.r.u2;
                }
                nl9Var.w();
                yh9 yh9Var = nl9Var.I;
                if (yh9Var != null && nl9Var.a != null) {
                    yh9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ((a89) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                break;
            case 8:
            default:
                View view = (View) obj2;
                if (((ni9[]) obj3)[0] != null && (view instanceof wl9)) {
                    ((wl9) view).A();
                    break;
                }
                break;
            case 9:
                hc9 hc9Var = (hc9) obj3;
                zef zefVar = (zef) obj;
                ic9 ic9Var = hc9Var.w;
                if (zefVar.a == 30) {
                    rhd rhdVar = hc9Var.b;
                    if (rhdVar == null) {
                        crc crcVar = hc9Var.c;
                        if (crcVar == null) {
                            brc brcVar = hc9Var.d;
                            if (brcVar == null) {
                                CharSequence charSequence = zefVar.m;
                                int i = ic9.u1;
                                ic9Var.G0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = brcVar.option;
                                if (bArr != null) {
                                    int i2 = ic9.u1;
                                    ic9Var.G0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            jgc jgcVar = crcVar.options.get(zefVar.d);
                            if (jgcVar != null) {
                                String str = jgcVar.text;
                                byte[] bArr2 = jgcVar.option;
                                int i3 = ic9.u1;
                                ic9Var.G0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        awc awcVar = rhdVar.options.get(zefVar.d);
                        if (awcVar != null) {
                            String str2 = awcVar.text;
                            byte[] bArr3 = awcVar.option;
                            int i4 = ic9.u1;
                            ic9Var.G0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // pm0
    public final void n(Canvas canvas, int i) {
        v29 v29Var = (v29) this.b;
        canvas.save();
        RectF rectF = v29Var.r;
        canvas.translate(-rectF.left, (-rectF.top) + pm.M(30.0f));
        v29Var.f(canvas, true, i);
        canvas.restore();
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((wq1) obj).c;
                ArrayList arrayList = proxyListActivity.I;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    yda.i((xda) obj2);
                }
                if (yda.x1 == null) {
                    proxyListActivity.d = false;
                }
                jq7.e().n(proxyListActivity, jq7.J4);
                jq7.e().k(jq7.J4, new Object[0]);
                jq7.e().b(proxyListActivity, jq7.J4);
                proxyListActivity.n0(true);
                st stVar = proxyListActivity.a;
                if (stVar != null) {
                    if (yda.x1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        stVar.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            case 3:
                l29 l29Var = (l29) ((yk8) obj).b;
                i3 = ((e) l29Var).currentAccount;
                p29 f = p29.f(i3);
                ArrayList arrayList2 = l29Var.b;
                int i5 = f.a;
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i6)).intValue()) == null) {
                        arrayList2.remove(i6);
                        i6--;
                    }
                    i6++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                        o29 c = f.c(((Integer) arrayList2.get(i7)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        o8e o8eVar = new o8e();
                        o8eVar.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i5).sendRequest(o8eVar, new gf1((byte) 8));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new czd(), null);
                            x8d c2 = rd7.w1(i5).c2(yhf.h(i5).e());
                            if (c2 != null) {
                                c2.flags2 &= -5;
                                c2.business_greeting_message = null;
                                hg7.c0(i5).r2(c2, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new bzd(), null);
                            x8d c22 = rd7.w1(i5).c2(yhf.h(i5).e());
                            if (c22 != null) {
                                c22.flags2 &= -9;
                                c22.business_away_message = null;
                                hg7.c0(i5).r2(c22, true);
                            }
                        }
                    }
                    f.l();
                    hg7 c0 = hg7.c0(i5);
                    c0.a.b(new q51(c0, arrayList2, (byte) 24));
                    jq7.f(i5).k(jq7.H1, new Object[0]);
                }
                l29Var.k0();
                break;
            default:
                ((uc7) obj).run();
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        lx8 lx8Var = (lx8) this.b;
        lx8Var.L = mbgVar.a.f(647);
        lx8Var.h.requestLayout();
        return mbg.b;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 25:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        yi9 yi9Var = (yi9) this.b;
        if (arrayList.isEmpty() || ((gg7) arrayList.get(0)).a <= 0) {
            return false;
        }
        yi9Var.run(((gg7) arrayList.get(0)).a);
        dk3Var.finishFragment();
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        yq9 yq9Var = (yq9) this.b;
        if (!z || z2) {
            return;
        }
        yq9Var.a();
    }

    public /* synthetic */ jx8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // gy9
    public final void h(float f) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }
}
