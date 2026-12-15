// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cu5 implements v22 {
    public final /* synthetic */ gu5 a;

    public cu5(gu5 gu5Var) {
        this.a = gu5Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override // v22
    public final void B0() {
        this.a.q();
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        gu5 gu5Var = this.a;
        e eVar = gu5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (b32Var = gu5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            b32Var.Y(i);
            if (i == 0) {
                gu5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = gu5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            mga mgaVar = new mga();
            arrayList.add(mgaVar);
            if (obj instanceof qu6) {
                qu6 qu6Var = (qu6) obj;
                String str = qu6Var.h;
                if (str != null) {
                    mgaVar.c = str;
                } else {
                    mgaVar.c = qu6Var.I;
                }
                mgaVar.e = qu6Var.c;
                mgaVar.f = qu6Var.g;
                mgaVar.k = qu6Var.s;
                mgaVar.p = qu6Var.d();
                mgaVar.o = qu6Var.b;
                mgaVar.z = qu6Var.m;
                mgaVar.q = true;
                CharSequence charSequence = qu6Var.a;
                mgaVar.d = charSequence != null ? charSequence.toString() : null;
                mgaVar.i = qu6Var.n;
                mgaVar.j = qu6Var.r;
                mgaVar.h = qu6Var.x;
                TLRPC.VideoSize videoSize = qu6Var.S;
                mgaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                String str2 = uu6Var.h;
                if (str2 != null) {
                    mgaVar.c = str2;
                } else {
                    mgaVar.l = uu6Var;
                }
                mgaVar.e = uu6Var.c;
                mgaVar.f = uu6Var.g;
                mgaVar.k = uu6Var.s;
                CharSequence charSequence2 = uu6Var.I;
                mgaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                mgaVar.i = uu6Var.n;
                mgaVar.j = uu6Var.r;
                mgaVar.h = uu6Var.x;
                TLRPC.BotInlineResult botInlineResult = uu6Var.N;
                if (botInlineResult != null && uu6Var.H) {
                    mgaVar.m = botInlineResult;
                    mgaVar.n = uu6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        gu5Var.e(arrayList, z5);
        if (i != 8) {
            gu5Var.c.W(true);
        }
    }

    @Override // v22
    public final void M0() {
        bm.w1(this.a.a.getFragmentView().findFocus());
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return false;
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
