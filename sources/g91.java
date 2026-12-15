// default package

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g91 extends v81 {
    public final /* synthetic */ j91 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g91(j91 j91Var) {
        super(j91Var, 3);
        this.n = j91Var;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        a91 a91Var = (a91) hh9Var.a;
        hoa hoaVar = (hoa) a91Var.b.getChildAt(0);
        o81 o81Var = ((c91) this.e.get(i)).d;
        boolean z = o81Var == a91Var.getTag();
        boolean z2 = i != this.e.size() - 1;
        a91Var.setTag(o81Var);
        j91 j91Var = this.n;
        db7 db7Var = o81Var.f;
        if (db7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = ilc.h(j91Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = o81Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = o81Var.b;
            String E = xf4.E(o81Var.a);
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
            document2.size = o81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (o81Var.e == null) {
                vv5 vv5Var = new vv5();
                o81Var.e = vv5Var;
                vv5Var.b = true;
                Utilities.e.b(new xw0(j91Var, o81Var, tL_documentAttributeAudio, (byte) 10));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = o81Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            db7 db7Var2 = new db7(j91Var.e.getCurrentAccount(), tL_message, false, false);
            o81Var.f = db7Var2;
            db7Var2.z0 = true;
            db7Var = db7Var2;
        }
        hoaVar.f(db7Var, z2);
        boolean z3 = o81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            hoaVar.h0 = !z3 ? 1.0f : 0.0f;
        }
        if (hoaVar.g0 != z4) {
            hoaVar.g0 = z4;
            hoaVar.invalidate();
        }
        a91Var.d = z2;
        a91Var.c.setText(bm.j0(o81Var.c, false, false));
        a91Var.a.a(this.n.h.j.contains(o81Var), z);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        a91 a91Var = new a91(this, viewGroup.getContext(), (byte) 1);
        a91Var.e = (byte) 3;
        f91 f91Var = new f91(this, viewGroup.getContext(), a91Var);
        f91Var.setCheckForButtonPress(true);
        a91Var.b.addView(f91Var);
        return new qf9(a91Var);
    }
}
