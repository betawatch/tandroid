// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pr5 implements q22 {
    public final /* synthetic */ tr5 a;

    public pr5(tr5 tr5Var) {
        this.a = tr5Var;
    }

    @Override // q22
    public final void R() {
        this.a.q();
    }

    @Override // q22
    public final void b0() {
        ol.u1(this.a.a.getFragmentView().findFocus());
    }

    @Override // q22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        tr5 tr5Var = this.a;
        e eVar = tr5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (w22Var = tr5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            w22Var.Y(i);
            if (i == 0) {
                tr5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = w22Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = tr5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            cda cdaVar = new cda();
            arrayList.add(cdaVar);
            if (obj instanceof ls6) {
                ls6 ls6Var = (ls6) obj;
                String str = ls6Var.h;
                if (str != null) {
                    cdaVar.c = str;
                } else {
                    cdaVar.c = ls6Var.I;
                }
                cdaVar.e = ls6Var.c;
                cdaVar.f = ls6Var.g;
                cdaVar.k = ls6Var.s;
                cdaVar.p = ls6Var.d();
                cdaVar.o = ls6Var.b;
                cdaVar.z = ls6Var.m;
                cdaVar.q = true;
                CharSequence charSequence = ls6Var.a;
                cdaVar.d = charSequence != null ? charSequence.toString() : null;
                cdaVar.i = ls6Var.n;
                cdaVar.j = ls6Var.r;
                cdaVar.h = ls6Var.x;
                TLRPC.VideoSize videoSize = ls6Var.S;
                cdaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof ps6) {
                ps6 ps6Var = (ps6) obj;
                String str2 = ps6Var.h;
                if (str2 != null) {
                    cdaVar.c = str2;
                } else {
                    cdaVar.l = ps6Var;
                }
                cdaVar.e = ps6Var.c;
                cdaVar.f = ps6Var.g;
                cdaVar.k = ps6Var.s;
                CharSequence charSequence2 = ps6Var.I;
                cdaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                cdaVar.i = ps6Var.n;
                cdaVar.j = ps6Var.r;
                cdaVar.h = ps6Var.x;
                TLRPC.BotInlineResult botInlineResult = ps6Var.N;
                if (botInlineResult != null && ps6Var.H) {
                    cdaVar.m = botInlineResult;
                    cdaVar.n = ps6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        tr5Var.e(arrayList, z5);
        if (i != 8) {
            tr5Var.c.W(true);
        }
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
