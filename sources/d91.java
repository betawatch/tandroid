// default package

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d91 extends s81 {
    public final /* synthetic */ g91 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d91(g91 g91Var) {
        super(g91Var, 3);
        this.n = g91Var;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        x81 x81Var = (x81) ig9Var.a;
        yma ymaVar = (yma) x81Var.b.getChildAt(0);
        l81 l81Var = ((z81) this.e.get(i)).d;
        boolean z = l81Var == x81Var.getTag();
        boolean z2 = i != this.e.size() - 1;
        x81Var.setTag(l81Var);
        g91 g91Var = this.n;
        pa7 pa7Var = l81Var.f;
        if (pa7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = njc.h(g91Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = l81Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = l81Var.b;
            String E = hf4.E(l81Var.a);
            TLRPC.Document document = tL_message.media.document;
            document.id = 0L;
            document.access_hash = 0L;
            document.file_reference = new byte[0];
            document.date = tL_message.date;
            if (E.length() <= 0) {
                E = "mp3";
            }
            document.mime_type = "audio/".concat(E);
            TLRPC.Document document2 = tL_message.media.document;
            document2.size = l81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (l81Var.e == null) {
                wu5 wu5Var = new wu5();
                l81Var.e = wu5Var;
                wu5Var.b = true;
                Utilities.e.b(new cw0(g91Var, l81Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = l81Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            pa7 pa7Var2 = new pa7(g91Var.e.getCurrentAccount(), tL_message, false, false);
            l81Var.f = pa7Var2;
            pa7Var2.z0 = true;
            pa7Var = pa7Var2;
        }
        ymaVar.f(pa7Var, z2);
        boolean z3 = l81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            ymaVar.h0 = !z3 ? 1.0f : 0.0f;
        }
        if (ymaVar.g0 != z4) {
            ymaVar.g0 = z4;
            ymaVar.invalidate();
        }
        x81Var.d = z2;
        x81Var.c.setText(bm.j0(l81Var.c, false, false));
        x81Var.a.a(this.n.h.j.contains(l81Var), z);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        x81 x81Var = new x81(this, viewGroup.getContext(), (byte) 1);
        x81Var.e = (byte) 3;
        c91 c91Var = new c91(this, viewGroup.getContext(), x81Var);
        c91Var.setCheckForButtonPress(true);
        x81Var.b.addView(c91Var);
        return new re9(x81Var);
    }
}
