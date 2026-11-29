// default package

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u81 extends j81 {
    public final /* synthetic */ x81 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u81(x81 x81Var) {
        super(x81Var, 3);
        this.n = x81Var;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        o81 o81Var = (o81) xa9Var.a;
        pha phaVar = (pha) o81Var.b.getChildAt(0);
        c81 c81Var = ((q81) this.e.get(i)).d;
        boolean z = c81Var == o81Var.getTag();
        boolean z2 = i != this.e.size() - 1;
        o81Var.setTag(c81Var);
        x81 x81Var = this.n;
        s67 s67Var = c81Var.f;
        if (s67Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = aec.h(x81Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = c81Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = c81Var.b;
            String D = ad4.D(c81Var.a);
            TLRPC.Document document = tL_message.media.document;
            document.id = 0L;
            document.access_hash = 0L;
            document.file_reference = new byte[0];
            document.date = tL_message.date;
            if (D.length() <= 0) {
                D = "mp3";
            }
            document.mime_type = "audio/".concat(D);
            TLRPC.Document document2 = tL_message.media.document;
            document2.size = c81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (c81Var.e == null) {
                er5 er5Var = new er5();
                c81Var.e = er5Var;
                er5Var.b = true;
                Utilities.e.c(new tv0(x81Var, c81Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = c81Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            s67 s67Var2 = new s67(x81Var.e.getCurrentAccount(), tL_message, false, false);
            c81Var.f = s67Var2;
            s67Var2.z0 = true;
            s67Var = s67Var2;
        }
        phaVar.f(s67Var, z2);
        boolean z3 = c81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            phaVar.h0 = !z3 ? 1.0f : 0.0f;
        }
        if (phaVar.g0 != z4) {
            phaVar.g0 = z4;
            phaVar.invalidate();
        }
        o81Var.d = z2;
        o81Var.c.setText(hm.i0(c81Var.c, false, false));
        o81Var.a.a(this.n.h.j.contains(c81Var), z);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        o81 o81Var = new o81(this, viewGroup.getContext(), (byte) 1);
        o81Var.e = (byte) 3;
        t81 t81Var = new t81(this, viewGroup.getContext(), o81Var);
        t81Var.setCheckForButtonPress(true);
        o81Var.b.addView(t81Var);
        return new e99(o81Var);
    }
}
