// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hu5 implements v22 {
    public final /* synthetic */ lu5 a;

    public hu5(lu5 lu5Var) {
        this.a = lu5Var;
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
        lu5 lu5Var = this.a;
        e eVar = lu5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (b32Var = lu5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            b32Var.Y(i);
            if (i == 0) {
                lu5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = lu5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            sga sgaVar = new sga();
            arrayList.add(sgaVar);
            if (obj instanceof wu6) {
                wu6 wu6Var = (wu6) obj;
                String str = wu6Var.h;
                if (str != null) {
                    sgaVar.c = str;
                } else {
                    sgaVar.c = wu6Var.I;
                }
                sgaVar.e = wu6Var.c;
                sgaVar.f = wu6Var.g;
                sgaVar.k = wu6Var.s;
                sgaVar.p = wu6Var.d();
                sgaVar.o = wu6Var.b;
                sgaVar.z = wu6Var.m;
                sgaVar.q = true;
                CharSequence charSequence = wu6Var.a;
                sgaVar.d = charSequence != null ? charSequence.toString() : null;
                sgaVar.i = wu6Var.n;
                sgaVar.j = wu6Var.r;
                sgaVar.h = wu6Var.x;
                TLRPC.VideoSize videoSize = wu6Var.S;
                sgaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof av6) {
                av6 av6Var = (av6) obj;
                String str2 = av6Var.h;
                if (str2 != null) {
                    sgaVar.c = str2;
                } else {
                    sgaVar.l = av6Var;
                }
                sgaVar.e = av6Var.c;
                sgaVar.f = av6Var.g;
                sgaVar.k = av6Var.s;
                CharSequence charSequence2 = av6Var.I;
                sgaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                sgaVar.i = av6Var.n;
                sgaVar.j = av6Var.r;
                sgaVar.h = av6Var.x;
                TLRPC.BotInlineResult botInlineResult = av6Var.N;
                if (botInlineResult != null && av6Var.H) {
                    sgaVar.m = botInlineResult;
                    sgaVar.n = av6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        lu5Var.e(arrayList, z5);
        if (i != 8) {
            lu5Var.c.W(true);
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
