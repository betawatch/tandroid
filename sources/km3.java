// default package

import android.app.Activity;
import android.graphics.Typeface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class km3 implements nu5 {
    public final /* synthetic */ zm3 a;

    public km3(zm3 zm3Var) {
        this.a = zm3Var;
    }

    @Override // nu5
    public final boolean B() {
        return true;
    }

    @Override // nu5
    public final void N(float f) {
        n41 n41Var = this.a.n4;
        if (n41Var != null) {
            ((e41) n41Var.e).setProgress(f * 0.9f);
        }
    }

    @Override // nu5
    public final void V(boolean z, boolean z2) {
        wie wieVar;
        wie wieVar2;
        zm3 zm3Var = this.a;
        n41 n41Var = zm3Var.n4;
        if (n41Var != null) {
            n41Var.b();
            zm3Var.n4 = null;
        }
        Activity parentActivity = zm3Var.getParentActivity();
        wieVar = ((e) zm3Var).resourceProvider;
        e41 e41Var = new e41(parentActivity, wieVar);
        d41 d41Var = new d41(e41Var, parentActivity);
        e41Var.b = d41Var;
        d41Var.setWillNotDraw(false);
        e41Var.addView(d41Var, nqh.i(32.0f, 32.0f, 8388627, 12.0f, 8.0f, 12.0f, 8.0f));
        cg0 cg0Var = new cg0(parentActivity);
        e41Var.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(14.0f));
        d41Var.addView(cg0Var, nqh.e(28, 28, 17));
        vo voVar = new vo(parentActivity, false, false, false);
        e41Var.d = voVar;
        voVar.setTypeface(Typeface.SANS_SERIF);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        e41Var.addView(voVar, nqh.i(-2.0f, 18.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        e41Var.setTextColor(e41Var.getThemedColor(aje.qj));
        e41Var.setBackground(e41Var.getThemedColor(aje.oj));
        if (z) {
            cg0Var.setImageBitmap(zm3Var.k4.r);
        } else {
            cg0Var.setImageBitmap(PhotoViewer.s0().E4.m());
        }
        Activity parentActivity2 = zm3Var.getParentActivity();
        wieVar2 = ((e) zm3Var).resourceProvider;
        l41 l41Var = new l41(wieVar2, parentActivity2, true);
        l41Var.e(ki6.M0(2131743009, null));
        l41Var.b = new ed3(this, (byte) 12);
        e41Var.setButton(l41Var);
        e41Var.getButton().setVisibility(8);
        voVar.c(ki6.M0(z2 ? 2131742138 : 2131742140, null), true, true);
        n41 b = u41.b0(zm3Var).b(e41Var, -1);
        zm3Var.n4 = b;
        b.s = false;
        b.i(false);
        n41 n41Var2 = zm3Var.n4;
        n41Var2.t = true;
        n41Var2.j();
    }

    @Override // nu5
    public final boolean d() {
        return true;
    }

    @Override // nu5
    public final ol8 getCloseIntoObject() {
        zm3 zm3Var = this.a;
        n41 n41Var = zm3Var.n4;
        if (n41Var == null) {
            return null;
        }
        e41 e41Var = (e41) n41Var.e;
        ol8 ol8Var = new ol8();
        int[] iArr = new int[2];
        cg0 cg0Var = e41Var.c;
        cg0 cg0Var2 = e41Var.c;
        cg0Var.getLocationInWindow(iArr);
        ol8Var.b = iArr[0];
        ol8Var.c = iArr[1];
        ol8Var.d = zm3Var.fragmentView;
        ImageReceiver imageReceiver = cg0Var2.getImageReceiver();
        ol8Var.a = imageReceiver;
        ol8Var.e = imageReceiver.o();
        ol8Var.i = 0;
        ol8Var.h = ol8Var.a.a1;
        ol8Var.k = cg0Var2.getScaleX();
        return ol8Var;
    }

    @Override // nu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // nu5
    public final void p(final p3c p3cVar, final p3c p3cVar2, final double d, final String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        nm.h3(new Runnable() { // from class: jm3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar;
                km3 km3Var = km3.this;
                zm3 zm3Var = km3Var.a;
                p3c p3cVar3 = p3cVar;
                p3c p3cVar4 = p3cVar2;
                TLRPC.VideoSize videoSize2 = videoSize;
                if (p3cVar3 == null && p3cVar4 == null && videoSize2 == null) {
                    zm3Var.l4 = photoSize2.location;
                    zm3Var.m4 = photoSize.location;
                } else {
                    if (zm3Var.l4 == null) {
                        return;
                    }
                    e9e e9eVar = new e9e();
                    if (p3cVar3 != null) {
                        e9eVar.file = p3cVar3;
                        e9eVar.flags |= 1;
                    }
                    if (p3cVar4 != null) {
                        e9eVar.video = p3cVar4;
                        int i = e9eVar.flags;
                        e9eVar.video_start_ts = d;
                        e9eVar.flags = i | 6;
                    }
                    if (videoSize2 != null) {
                        e9eVar.video_emoji_markup = videoSize2;
                        e9eVar.flags |= 16;
                    }
                    zm3Var.getConnectionsManager().sendRequest(e9eVar, new lk1(km3Var, str, z, (byte) 2));
                }
                aVar = ((e) zm3Var).actionBar;
                aVar.y().requestLayout();
            }
        });
    }

    @Override // nu5
    public final void c0() {
    }
}
