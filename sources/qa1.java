// default package

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qa1 extends ga1 {
    public final /* synthetic */ ta1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa1(ta1 ta1Var) {
        super(ta1Var, 3);
        this.n = ta1Var;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        ka1 ka1Var = (ka1) qo9Var.a;
        nwa nwaVar = (nwa) ka1Var.b.getChildAt(0);
        z91 z91Var = ((ma1) this.e.get(i)).d;
        boolean z = z91Var == ka1Var.getTag();
        boolean z2 = i != this.e.size() - 1;
        ka1Var.setTag(z91Var);
        ta1 ta1Var = this.n;
        hh7 hh7Var = z91Var.f;
        if (hh7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = aee.h(ta1Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = z91Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = z91Var.b;
            String F = gk4.F(z91Var.a);
            TLRPC.Document document = tL_message.media.document;
            document.id = 0L;
            document.access_hash = 0L;
            document.file_reference = new byte[0];
            document.date = tL_message.date;
            if (F.length() <= 0) {
                F = "mp3";
            }
            document.mime_type = "audio/".concat(F);
            TLRPC.Document document2 = tL_message.media.document;
            document2.size = z91Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (z91Var.e == null) {
                n16 n16Var = new n16();
                z91Var.e = n16Var;
                n16Var.b = true;
                Utilities.e.b(new fy0(ta1Var, z91Var, tL_documentAttributeAudio, (byte) 10));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = z91Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            hh7 hh7Var2 = new hh7(ta1Var.e.getCurrentAccount(), tL_message, false, false);
            z91Var.f = hh7Var2;
            hh7Var2.z0 = true;
            hh7Var = hh7Var2;
        }
        nwaVar.f(hh7Var, z2);
        boolean z3 = z91Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            nwaVar.k0 = !z3 ? 1.0f : 0.0f;
        }
        if (nwaVar.j0 != z4) {
            nwaVar.j0 = z4;
            nwaVar.invalidate();
        }
        ka1Var.d = z2;
        ka1Var.c.setText(an.j0(z91Var.c, false, false));
        ka1Var.a.a(this.n.h.j.contains(z91Var), z);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        ka1 ka1Var = new ka1(this, viewGroup.getContext(), (byte) 1);
        ka1Var.e = (byte) 3;
        pa1 pa1Var = new pa1(this, viewGroup.getContext(), ka1Var);
        pa1Var.setCheckForButtonPress(true);
        ka1Var.b.addView(pa1Var);
        return new zm9(ka1Var);
    }
}
