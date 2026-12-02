// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class uq5 implements d22 {
    public final /* synthetic */ yq5 a;

    public uq5(yq5 yq5Var) {
        this.a = yq5Var;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // d22
    public final void L() {
        this.a.q();
    }

    @Override // d22
    public final void b0() {
        gl.u1(this.a.a.getFragmentView().findFocus());
    }

    @Override // d22
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j22 j22Var;
        yq5 yq5Var = this.a;
        e eVar = yq5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (j22Var = yq5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            j22Var.Y(i);
            if (i == 0) {
                yq5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = j22Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = yq5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            nca ncaVar = new nca();
            arrayList.add(ncaVar);
            if (obj instanceof rr6) {
                rr6 rr6Var = (rr6) obj;
                String str = rr6Var.h;
                if (str != null) {
                    ncaVar.c = str;
                } else {
                    ncaVar.c = rr6Var.I;
                }
                ncaVar.e = rr6Var.c;
                ncaVar.f = rr6Var.g;
                ncaVar.k = rr6Var.s;
                ncaVar.p = rr6Var.d();
                ncaVar.o = rr6Var.b;
                ncaVar.z = rr6Var.m;
                ncaVar.q = true;
                CharSequence charSequence = rr6Var.a;
                ncaVar.d = charSequence != null ? charSequence.toString() : null;
                ncaVar.i = rr6Var.n;
                ncaVar.j = rr6Var.r;
                ncaVar.h = rr6Var.x;
                TLRPC.VideoSize videoSize = rr6Var.S;
                ncaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof vr6) {
                vr6 vr6Var = (vr6) obj;
                String str2 = vr6Var.h;
                if (str2 != null) {
                    ncaVar.c = str2;
                } else {
                    ncaVar.l = vr6Var;
                }
                ncaVar.e = vr6Var.c;
                ncaVar.f = vr6Var.g;
                ncaVar.k = vr6Var.s;
                CharSequence charSequence2 = vr6Var.I;
                ncaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                ncaVar.i = vr6Var.n;
                ncaVar.j = vr6Var.r;
                ncaVar.h = vr6Var.x;
                TLRPC.BotInlineResult botInlineResult = vr6Var.N;
                if (botInlineResult != null && vr6Var.H) {
                    ncaVar.m = botInlineResult;
                    ncaVar.n = vr6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        yq5Var.e(arrayList, z5);
        if (i != 8) {
            yq5Var.c.W(true);
        }
    }

    @Override // d22
    public final void f0(Object obj) {
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
