// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class qr5 implements r22 {
    public final /* synthetic */ ur5 a;

    public qr5(ur5 ur5Var) {
        this.a = ur5Var;
    }

    @Override // r22
    public final void R() {
        this.a.q();
    }

    @Override // r22
    public final void b0() {
        pl.v1(this.a.a.getFragmentView().findFocus());
    }

    @Override // r22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // r22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        x22 x22Var;
        ur5 ur5Var = this.a;
        e eVar = ur5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (x22Var = ur5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            x22Var.Y(i);
            if (i == 0) {
                ur5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = x22Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = ur5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            cda cdaVar = new cda();
            arrayList.add(cdaVar);
            if (obj instanceof ms6) {
                ms6 ms6Var = (ms6) obj;
                String str = ms6Var.h;
                if (str != null) {
                    cdaVar.c = str;
                } else {
                    cdaVar.c = ms6Var.I;
                }
                cdaVar.e = ms6Var.c;
                cdaVar.f = ms6Var.g;
                cdaVar.k = ms6Var.s;
                cdaVar.p = ms6Var.d();
                cdaVar.o = ms6Var.b;
                cdaVar.z = ms6Var.m;
                cdaVar.q = true;
                CharSequence charSequence = ms6Var.a;
                cdaVar.d = charSequence != null ? charSequence.toString() : null;
                cdaVar.i = ms6Var.n;
                cdaVar.j = ms6Var.r;
                cdaVar.h = ms6Var.x;
                TLRPC.VideoSize videoSize = ms6Var.S;
                cdaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof qs6) {
                qs6 qs6Var = (qs6) obj;
                String str2 = qs6Var.h;
                if (str2 != null) {
                    cdaVar.c = str2;
                } else {
                    cdaVar.l = qs6Var;
                }
                cdaVar.e = qs6Var.c;
                cdaVar.f = qs6Var.g;
                cdaVar.k = qs6Var.s;
                CharSequence charSequence2 = qs6Var.I;
                cdaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                cdaVar.i = qs6Var.n;
                cdaVar.j = qs6Var.r;
                cdaVar.h = qs6Var.x;
                TLRPC.BotInlineResult botInlineResult = qs6Var.N;
                if (botInlineResult != null && qs6Var.H) {
                    cdaVar.m = botInlineResult;
                    cdaVar.n = qs6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        ur5Var.e(arrayList, z5);
        if (i != 8) {
            ur5Var.c.W(true);
        }
    }

    @Override // r22
    public final boolean x() {
        return false;
    }

    @Override // r22
    public final boolean z0() {
        return false;
    }

    @Override // r22
    public final void e0(Object obj) {
    }

    @Override // r22
    public final void p0(TLRPC.User user) {
    }

    @Override // r22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
