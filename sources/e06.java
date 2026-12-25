// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e06 implements s42 {
    public final /* synthetic */ i06 a;

    public e06(i06 i06Var) {
        this.a = i06Var;
    }

    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y42 y42Var;
        i06 i06Var = this.a;
        e eVar = i06Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (y42Var = i06Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            y42Var.X(i);
            if (i == 0) {
                i06Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = y42Var.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = i06Var.c.s1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            dpa dpaVar = new dpa();
            arrayList.add(dpaVar);
            if (obj instanceof l17) {
                l17 l17Var = (l17) obj;
                String str = l17Var.h;
                if (str != null) {
                    dpaVar.c = str;
                } else {
                    dpaVar.c = l17Var.I;
                }
                dpaVar.e = l17Var.c;
                dpaVar.f = l17Var.g;
                dpaVar.k = l17Var.s;
                dpaVar.p = l17Var.d();
                dpaVar.o = l17Var.b;
                dpaVar.z = l17Var.m;
                dpaVar.q = true;
                CharSequence charSequence = l17Var.a;
                dpaVar.d = charSequence != null ? charSequence.toString() : null;
                dpaVar.i = l17Var.n;
                dpaVar.j = l17Var.r;
                dpaVar.h = l17Var.x;
                TLRPC.VideoSize videoSize = l17Var.S;
                dpaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof p17) {
                p17 p17Var = (p17) obj;
                String str2 = p17Var.h;
                if (str2 != null) {
                    dpaVar.c = str2;
                } else {
                    dpaVar.l = p17Var;
                }
                dpaVar.e = p17Var.c;
                dpaVar.f = p17Var.g;
                dpaVar.k = p17Var.s;
                CharSequence charSequence2 = p17Var.I;
                dpaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                dpaVar.i = p17Var.n;
                dpaVar.j = p17Var.r;
                dpaVar.h = p17Var.x;
                TLRPC.BotInlineResult botInlineResult = p17Var.N;
                if (botInlineResult != null && p17Var.H) {
                    dpaVar.m = botInlineResult;
                    dpaVar.n = p17Var.O;
                }
                System.currentTimeMillis();
            }
        }
        i06Var.e(arrayList, z5);
        if (i != 8) {
            i06Var.c.V(true);
        }
    }

    @Override // s42
    public final boolean K() {
        return false;
    }

    @Override // s42
    public final boolean M0() {
        return false;
    }

    @Override // s42
    public final void g0() {
        this.a.q();
    }

    @Override // s42
    public final void j0() {
        cn.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override // s42
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override // s42
    public final void A0(TLRPC.User user) {
    }

    @Override // s42
    public final void x0(Object obj) {
    }

    @Override // s42
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
