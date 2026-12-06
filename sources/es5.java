// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class es5 implements v22 {
    public final /* synthetic */ is5 a;

    public es5(is5 is5Var) {
        this.a = is5Var;
    }

    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        is5 is5Var = this.a;
        e eVar = is5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (b32Var = is5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            b32Var.Y(i);
            if (i == 0) {
                is5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = is5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            uea ueaVar = new uea();
            arrayList.add(ueaVar);
            if (obj instanceof ct6) {
                ct6 ct6Var = (ct6) obj;
                String str = ct6Var.h;
                if (str != null) {
                    ueaVar.c = str;
                } else {
                    ueaVar.c = ct6Var.I;
                }
                ueaVar.e = ct6Var.c;
                ueaVar.f = ct6Var.g;
                ueaVar.k = ct6Var.s;
                ueaVar.p = ct6Var.d();
                ueaVar.o = ct6Var.b;
                ueaVar.z = ct6Var.m;
                ueaVar.q = true;
                CharSequence charSequence = ct6Var.a;
                ueaVar.d = charSequence != null ? charSequence.toString() : null;
                ueaVar.i = ct6Var.n;
                ueaVar.j = ct6Var.r;
                ueaVar.h = ct6Var.x;
                TLRPC.VideoSize videoSize = ct6Var.S;
                ueaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof gt6) {
                gt6 gt6Var = (gt6) obj;
                String str2 = gt6Var.h;
                if (str2 != null) {
                    ueaVar.c = str2;
                } else {
                    ueaVar.l = gt6Var;
                }
                ueaVar.e = gt6Var.c;
                ueaVar.f = gt6Var.g;
                ueaVar.k = gt6Var.s;
                CharSequence charSequence2 = gt6Var.I;
                ueaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                ueaVar.i = gt6Var.n;
                ueaVar.j = gt6Var.r;
                ueaVar.h = gt6Var.x;
                TLRPC.BotInlineResult botInlineResult = gt6Var.N;
                if (botInlineResult != null && gt6Var.H) {
                    ueaVar.m = botInlineResult;
                    ueaVar.n = gt6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        is5Var.e(arrayList, z5);
        if (i != 8) {
            is5Var.c.W(true);
        }
    }

    @Override // v22
    public final boolean I0() {
        return false;
    }

    @Override // v22
    public final void Q() {
        this.a.q();
    }

    @Override // v22
    public final void e0() {
        ul.v1(this.a.a.getFragmentView().findFocus());
    }

    @Override // v22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // v22
    public final boolean x() {
        return false;
    }

    @Override // v22
    public final void h0(Object obj) {
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
