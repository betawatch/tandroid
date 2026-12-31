// default package

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b91 extends r81 {
    public final /* synthetic */ e91 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b91(e91 e91Var) {
        super(e91Var, 3);
        this.n = e91Var;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        v81 v81Var = (v81) rc9Var.a;
        mia miaVar = (mia) v81Var.b.getChildAt(0);
        k81 k81Var = ((x81) this.e.get(i)).d;
        boolean z = k81Var == v81Var.getTag();
        boolean z2 = i != this.e.size() - 1;
        v81Var.setTag(k81Var);
        e91 e91Var = this.n;
        z77 z77Var = k81Var.f;
        if (z77Var == null) {
            thc thcVar = new thc();
            thcVar.out = true;
            thcVar.id = i;
            thcVar.peer_id = new wnc();
            wnc wncVar = new wnc();
            thcVar.from_id = wncVar;
            bnc bncVar = thcVar.peer_id;
            long e = zhf.h(e91Var.e.getCurrentAccount()).e();
            wncVar.user_id = e;
            bncVar.user_id = e;
            thcVar.date = (int) (System.currentTimeMillis() / 1000);
            thcVar.message = "";
            thcVar.attachPath = k81Var.a.getPath();
            rfc rfcVar = new rfc();
            thcVar.media = rfcVar;
            rfcVar.flags |= 3;
            rfcVar.document = new TLRPC.TL_document();
            thcVar.flags |= 768;
            thcVar.dialog_id = k81Var.b;
            String F = le4.F(k81Var.a);
            TLRPC.Document document = thcVar.media.document;
            document.id = 0L;
            document.access_hash = 0L;
            document.file_reference = new byte[0];
            document.date = thcVar.date;
            if (F.length() <= 0) {
                F = "mp3";
            }
            document.mime_type = "audio/".concat(F);
            TLRPC.Document document2 = thcVar.media.document;
            document2.size = k81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (k81Var.e == null) {
                rs5 rs5Var = new rs5();
                k81Var.e = rs5Var;
                rs5Var.b = true;
                Utilities.e.b(new zv0(e91Var, k81Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            thcVar.media.document.attributes.add(tL_documentAttributeAudio);
            mvb mvbVar = new mvb();
            mvbVar.file_name = k81Var.a.getName();
            thcVar.media.document.attributes.add(mvbVar);
            z77 z77Var2 = new z77(e91Var.e.getCurrentAccount(), thcVar, false, false);
            k81Var.f = z77Var2;
            z77Var2.z0 = true;
            z77Var = z77Var2;
        }
        miaVar.f(z77Var, z2);
        boolean z3 = k81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            miaVar.k0 = !z3 ? 1.0f : 0.0f;
        }
        if (miaVar.j0 != z4) {
            miaVar.j0 = z4;
            miaVar.invalidate();
        }
        v81Var.d = z2;
        v81Var.c.setText(pm.j0(k81Var.c, false, false));
        v81Var.a.a(this.n.h.j.contains(k81Var), z);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        v81 v81Var = new v81(this, viewGroup.getContext(), (byte) 1);
        v81Var.e = (byte) 3;
        a91 a91Var = new a91(this, viewGroup.getContext(), v81Var);
        a91Var.setCheckForButtonPress(true);
        v81Var.b.addView(a91Var);
        return new bb9(v81Var);
    }
}
