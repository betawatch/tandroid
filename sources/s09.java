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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s09 implements lx7, te, sm0, p79, hb9, wjf, vv3, sj9, dl3, q2a, up9, vh0, gn0, xq5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s09(rg3 rg3Var, sd9 sd9Var) {
        this.a = (byte) 8;
        this.b = rg3Var;
    }

    @Override // dl3
    public final boolean J() {
        return false;
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        gv9 gv9Var = (gv9) this.b;
        if (!z || z2) {
            return;
        }
        gv9Var.a();
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        u09 u09Var = (u09) this.b;
        u09Var.L = qbgVar.a.f(647);
        u09Var.h.requestLayout();
        return qbg.b;
    }

    public final void a(int i) {
        gj9 gj9Var = (gj9) this.b;
        gj9Var.c = i;
        gj9Var.e(i);
    }

    public final void b(Canvas canvas) {
        dv9 dv9Var = (dv9) this.b;
        Paint paint = dv9Var.N;
        RectF rectF = dv9Var.d;
        dv9Var.d(canvas);
        ev9 ev9Var = dv9Var.S;
        FrameLayout frameLayout = ev9Var.h;
        TextureView textureView = ev9Var.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - ev9Var.X) * pm.M(12.0f);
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

    @Override // sj9
    public final wx5 d(gk9 gk9Var) {
        return wx5.K((zk9) ((je8) this.b).b, gk9Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        ((RtpSender) this.b).lambda$dispose$8(j);
    }

    @Override // gn0
    public final int e(wue wueVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        j89 j89Var;
        k89 k89Var = (k89) this.b;
        ArrayList arrayList = k89Var.n;
        if (k89Var.f.d(i) != 0 || (j89Var = k89Var.J) == null) {
            return true;
        }
        j89Var.c(z77.G1(((rgc) arrayList.get(i)).peer_id), (rgc) arrayList.get(i));
        return true;
    }

    @Override // q2a
    public final void g(float f) {
        z77 z77Var = ((ao9) this.b).c0;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.x().f0(z77Var, f);
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ((rb9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                break;
            case 8:
            default:
                View view = (View) obj2;
                if (((om9[]) obj3)[0] != null && (view instanceof cq9)) {
                    ((cq9) view).A();
                    break;
                }
                break;
            case 9:
                ag9 ag9Var = (ag9) obj3;
                aff affVar = (aff) obj;
                bg9 bg9Var = ag9Var.w;
                if (affVar.a == 30) {
                    nhd nhdVar = ag9Var.b;
                    if (nhdVar == null) {
                        lrc lrcVar = ag9Var.c;
                        if (lrcVar == null) {
                            krc krcVar = ag9Var.d;
                            if (krcVar == null) {
                                CharSequence charSequence = affVar.m;
                                int i = bg9.u1;
                                bg9Var.F0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = krcVar.option;
                                if (bArr != null) {
                                    int i2 = bg9.u1;
                                    bg9Var.F0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            rhc rhcVar = lrcVar.options.get(affVar.d);
                            if (rhcVar != null) {
                                String str = rhcVar.text;
                                byte[] bArr2 = rhcVar.option;
                                int i3 = bg9.u1;
                                bg9Var.F0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        dwc dwcVar = nhdVar.options.get(affVar.d);
                        if (dwcVar != null) {
                            String str2 = dwcVar.text;
                            byte[] bArr3 = dwcVar.option;
                            int i4 = bg9.u1;
                            bg9Var.F0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // vv3
    public final void l() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                vj9 vj9Var = (vj9) obj;
                gk9 gk9Var = vj9Var.d;
                hm0 hm0Var = vj9Var.f;
                if (hm0Var != null) {
                    hm0Var.s = true;
                    hm0Var.r = gk9Var.u2;
                }
                if (hm0Var != null) {
                    wjc wjcVar = hm0Var.b;
                    if (wjcVar instanceof mkc) {
                        ((mkc) wjcVar).title = eq9.f(gk9Var.getText());
                    }
                }
                xl9 xl9Var = vj9Var.h;
                if (xl9Var != null && vj9Var.f != null) {
                    xl9Var.a.f4();
                    break;
                }
                break;
            case 17:
                ((np9) obj).h();
                break;
            default:
                tp9 tp9Var = (tp9) obj;
                hm0 hm0Var2 = tp9Var.a;
                if (hm0Var2 != null) {
                    hm0Var2.s = true;
                    hm0Var2.r = tp9Var.r.u2;
                }
                tp9Var.w();
                wl9 wl9Var = tp9Var.I;
                if (wl9Var != null && tp9Var.a != null) {
                    wl9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // sm0
    public final void n(Canvas canvas, int i) {
        i69 i69Var = (i69) this.b;
        canvas.save();
        RectF rectF = i69Var.r;
        canvas.translate(-rectF.left, (-rectF.top) + pm.M(30.0f));
        i69Var.f(canvas, true, i);
        canvas.restore();
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((aa2) obj).c;
                ArrayList arrayList = proxyListActivity.I;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    oia.i((nia) obj2);
                }
                if (oia.x1 == null) {
                    proxyListActivity.d = false;
                }
                ws7.e().n(proxyListActivity, ws7.J4);
                ws7.e().k(ws7.J4, new Object[0]);
                ws7.e().b(proxyListActivity, ws7.J4);
                proxyListActivity.o0(true);
                st stVar = proxyListActivity.a;
                if (stVar != null) {
                    if (oia.x1 == null) {
                        i2 = proxyListActivity.useProxyRow;
                        stVar.h(i2, 0);
                    }
                    proxyListActivity.a.F();
                    break;
                }
                break;
            case 3:
                y59 y59Var = (y59) ((po8) obj).b;
                i3 = ((e) y59Var).currentAccount;
                c69 f = c69.f(i3);
                ArrayList arrayList2 = y59Var.b;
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
                        b69 c = f.c(((Integer) arrayList2.get(i7)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        j8e j8eVar = new j8e();
                        j8eVar.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i5).sendRequest(j8eVar, new mf1((byte) 8));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new xyd(), null);
                            t8d c2 = gg7.w1(i5).c2(zhf.h(i5).e());
                            if (c2 != null) {
                                c2.flags2 &= -5;
                                c2.business_greeting_message = null;
                                wi7.c0(i5).r2(c2, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new wyd(), null);
                            t8d c22 = gg7.w1(i5).c2(zhf.h(i5).e());
                            if (c22 != null) {
                                c22.flags2 &= -9;
                                c22.business_away_message = null;
                                wi7.c0(i5).r2(c22, true);
                            }
                        }
                    }
                    f.l();
                    wi7 c0 = wi7.c0(i5);
                    c0.a.b(new w51(c0, arrayList2, (byte) 24));
                    ws7.f(i5).k(ws7.H1, new Object[0]);
                }
                y59Var.l0();
                break;
            default:
                ((jf7) obj).run();
                break;
        }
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

    @Override // dl3
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        an9 an9Var = (an9) this.b;
        if (arrayList.isEmpty() || ((vi7) arrayList.get(0)).a <= 0) {
            return false;
        }
        an9Var.run(((vi7) arrayList.get(0)).a);
        jl3Var.finishFragment();
        return true;
    }

    @Override // dl3
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    public /* synthetic */ s09(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // q2a
    public final void h(float f) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }
}
