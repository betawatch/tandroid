// default package

import android.content.Context;
import android.database.Cursor;
import android.graphics.Canvas;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uia extends e11 implements m28, zw3, zf4 {
    public String A2;
    public int B2;
    public final ria C2;
    public boolean D2;
    public final bp0 R1;
    public final int S1;
    public boolean T1;
    public final uia U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final rp7 Y1;
    public final ege Z1;
    public hh7 a2;
    public boolean b2;
    public boolean c2;
    public final FrameLayout d2;
    public final r42 e2;
    public final jx3 f2;
    public final ab5 g2;
    public final sd0 h2;
    public kce i2;
    public hh7 j2;
    public String k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public String p2;
    public int q2;
    public final ria r2;
    public String s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public TLRPC.User w2;
    public boolean x2;
    public boolean y2;
    public int z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [ria] */
    /* JADX WARN: Type inference failed for: r1v3, types: [ria] */
    public uia(Context context, boolean z, uia uiaVar, ege egeVar, ta3 ta3Var) {
        super(2, (bqd) ta3Var, context, true);
        go0 go0Var;
        final byte b = 2;
        final byte b2 = 1;
        c93 c93Var = c93.h;
        this.R1 = new bp0(0, this, c93Var, 380L, false);
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.q2 = -1;
        this.r2 = new Runnable(this) { // from class: ria
            public final /* synthetic */ uia b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b2) {
                    case 0:
                        uia uiaVar2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    query.getInt(0);
                                    String string = query.getString(1);
                                    String string2 = query.getString(2);
                                    String string3 = query.getString(3);
                                    int i2 = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(string3);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = aee.h(uiaVar2.a).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = string3;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = gk4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = i2;
                                    tL_documentAttributeAudio.title = string2;
                                    tL_documentAttributeAudio.performer = string;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    arrayList.add(new hh7(uiaVar2.a, tL_message, false, true));
                                    i--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            lk4.g(e2, true);
                        }
                        an.h3(new wz9(uiaVar2, arrayList, (byte) 28));
                        return;
                    case 1:
                        this.b.Y0();
                        return;
                    default:
                        this.b.X0();
                        return;
                }
            }
        };
        this.z2 = -1;
        this.B2 = -2000000000;
        this.C2 = new Runnable(this) { // from class: ria
            public final /* synthetic */ uia b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        uia uiaVar2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    query.getInt(0);
                                    String string = query.getString(1);
                                    String string2 = query.getString(2);
                                    String string3 = query.getString(3);
                                    int i2 = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(string3);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = aee.h(uiaVar2.a).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = string3;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = gk4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = i2;
                                    tL_documentAttributeAudio.title = string2;
                                    tL_documentAttributeAudio.performer = string;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    arrayList.add(new hh7(uiaVar2.a, tL_message, false, true));
                                    i--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            lk4.g(e2, true);
                        }
                        an.h3(new wz9(uiaVar2, arrayList, (byte) 28));
                        return;
                    case 1:
                        this.b.Y0();
                        return;
                    default:
                        this.b.X0();
                        return;
                }
            }
        };
        this.t1 = 0.35f;
        D();
        P0();
        this.B1 = an.M(4.0f);
        this.C1 = an.M(-20.0f);
        this.T1 = z;
        this.S1 = bx3.q(this.a).k();
        this.U1 = uiaVar;
        this.Z1 = egeVar;
        ab5 d = this.Y0.d(new tia(this));
        this.g2 = d;
        final byte b3 = 0;
        if (Build.VERSION.SDK_INT < 31 || !pwa.f()) {
            this.f2 = null;
            go0Var = new go0(d, d, d);
        } else {
            jx3 jx3Var = new jx3(false);
            this.f2 = jx3Var;
            this.Y0.a(jx3Var);
            eb5 eb5Var = new eb5(d);
            eb5Var.f = d;
            eb5Var.d = jx3Var;
            eb5Var.e = -2;
            go0Var = new go0(eb5Var, eb5Var, eb5Var);
            go0Var.k = true;
            int M = gl6.e(262144) ? an.M(8.0f) : an.M(48.0f);
            go0Var.d = M;
            go0Var.e = M;
            go0Var.j = this.Y0;
        }
        this.h2 = new sd0(this, (byte) 11);
        int i = fqd.U6;
        r42 r42Var = new r42(context, i, ta3Var);
        this.e2 = r42Var;
        r42Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d2 = frameLayout;
        hz4 hz4Var = new hz4(context, ta3Var);
        hz4Var.r.setOnFocusChangeListener(new c04(this, (byte) 3));
        hz4Var.x = true;
        hz4Var.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        hz4Var.updateColors();
        hz4Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        hz4Var.r.addTextChangedListener(new gs6(this, (byte) 15));
        hz4Var.r.setHint(oo6.M0(2131745398, null));
        frameLayout.addView(r42Var, hyg.g());
        frameLayout.addView(hz4Var, hyg.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        hz4Var.setupBlurredBackground(go0Var.c(hz4Var, d0g.o(ta3Var), false));
        frameLayout.setPadding(an.M(8.0f) + this.v0, 0, an.M(8.0f) + this.v0, 0);
        this.b.addView(frameLayout, hyg.e(-1, -2, 55));
        q0(i);
        pn9 pn9Var = this.m1;
        int i2 = this.v0;
        pn9Var.setPadding(i2, 0, i2, 0);
        this.m1.z1();
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93Var);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        if (z) {
            this.Y1 = null;
            if (this.T1 && !this.D2) {
                this.D2 = true;
                Utilities.e.b(new Runnable(this) { // from class: ria
                    public final /* synthetic */ uia b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b3) {
                            case 0:
                                uia uiaVar2 = this.b;
                                String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                                ArrayList arrayList = new ArrayList();
                                try {
                                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                                    int i3 = -2000000000;
                                    while (query.moveToNext()) {
                                        try {
                                            query.getInt(0);
                                            String string = query.getString(1);
                                            String string2 = query.getString(2);
                                            String string3 = query.getString(3);
                                            int i22 = (int) (query.getLong(4) / 1000);
                                            query.getString(5);
                                            File file = new File(string3);
                                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                            tL_message.out = true;
                                            tL_message.id = i3;
                                            tL_message.peer_id = new TLRPC.TL_peerUser();
                                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                            tL_message.from_id = tL_peerUser;
                                            TLRPC.Peer peer = tL_message.peer_id;
                                            long e = aee.h(uiaVar2.a).e();
                                            tL_peerUser.user_id = e;
                                            peer.user_id = e;
                                            tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                            tL_message.message = "";
                                            tL_message.attachPath = string3;
                                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                            tL_message.media = tL_messageMediaDocument;
                                            tL_messageMediaDocument.flags |= 3;
                                            tL_messageMediaDocument.document = new TLRPC.TL_document();
                                            tL_message.flags |= 768;
                                            String F = gk4.F(file);
                                            TLRPC.Document document = tL_message.media.document;
                                            document.id = 0L;
                                            document.access_hash = 0L;
                                            document.file_reference = new byte[0];
                                            document.date = tL_message.date;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("audio/");
                                            if (F.length() <= 0) {
                                                F = "mp3";
                                            }
                                            sb.append(F);
                                            document.mime_type = sb.toString();
                                            tL_message.media.document.size = (int) file.length();
                                            tL_message.media.document.dc_id = 0;
                                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                            tL_documentAttributeAudio.duration = i22;
                                            tL_documentAttributeAudio.title = string2;
                                            tL_documentAttributeAudio.performer = string;
                                            tL_documentAttributeAudio.flags |= 3;
                                            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                            tL_documentAttributeFilename.file_name = file.getName();
                                            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                            arrayList.add(new hh7(uiaVar2.a, tL_message, false, true));
                                            i3--;
                                        } finally {
                                        }
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    lk4.g(e2, true);
                                }
                                an.h3(new wz9(uiaVar2, arrayList, (byte) 28));
                                return;
                            case 1:
                                this.b.Y0();
                                return;
                            default:
                                this.b.X0();
                                return;
                        }
                    }
                });
            }
        } else {
            int i3 = this.a;
            rp7 rp7Var = new rp7(i3, aee.h(i3).e());
            this.Y1 = rp7Var;
            rp7Var.b();
            Y0();
            X0();
        }
        this.m1.setOnScrollListener(new nj7(this, (byte) 20));
        this.m1.setOnItemClickListener(new ht((Object) this, (Object) egeVar, (Object) ta3Var, (byte) 4));
        this.Y0.b(this.m1);
        this.Y0.i(this.b);
        this.Y0.a = new tia(this);
    }

    public static boolean Z0(String str, String str2, String str3) {
        if (str3 == null) {
            return false;
        }
        String lowerCase = str3.toLowerCase();
        if (lowerCase.startsWith(str) || dd9.s(" ", str, lowerCase)) {
            return true;
        }
        String N3 = an.N3(lowerCase);
        return N3.startsWith(str2) || N3.contains(" ".concat(str2));
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, false, new qia(this, (byte) 0), this.K0);
        this.i2 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131744058, null);
    }

    @Override // e11
    public final void N0(Canvas canvas, View view) {
        a1();
        super.N0(canvas, view);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            r42 r42Var = this.e2;
            r42Var.setAlpha(f);
            r42Var.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    @Override // zw3
    public final void S(String str) {
        hh7 hh7Var = this.a2;
        if (hh7Var == null || !TextUtils.equals(hh7Var.W0(), str)) {
            return;
        }
        this.Z1.a(this.a2);
        uia uiaVar = this.U1;
        if (uiaVar != null) {
            uiaVar.dismiss();
        }
        dismiss();
    }

    public final int U0(boolean z, ArrayList arrayList, String str, ArrayList arrayList2, boolean z2, boolean z3, int i) {
        int i2;
        int i3 = 0;
        if (arrayList2 != null && (!arrayList2.isEmpty() || z2)) {
            ArrayList arrayList3 = new ArrayList();
            String str2 = this.k2;
            String lowerCase = str2 == null ? null : str2.toLowerCase();
            String N3 = an.N3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                hh7 hh7Var = (hh7) obj;
                if (!z) {
                    hh7Var.Y5(this.k2, true);
                    arrayList3.add(hh7Var);
                } else if (TextUtils.isEmpty(lowerCase) || arrayList2 == this.W1) {
                    hh7Var.Y5(null, true);
                    arrayList3.add(hh7Var);
                } else {
                    String C1 = hh7Var.C1(true);
                    String A1 = hh7Var.A1(true);
                    if (Z0(lowerCase, N3, C1) || Z0(lowerCase, N3, A1)) {
                        hh7Var.Y5(this.k2, true);
                        arrayList3.add(hh7Var);
                    }
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (arrayList.isEmpty() || arrayList.size() <= 1) {
                    i2 = 0;
                } else {
                    arrayList.add(zae.E(null));
                    i2 = an.M(12.0f);
                }
                this.i2.V();
                arrayList.add(zae.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    u42 u42Var = new u42(this, (byte) 9);
                    int i5 = mwa.b;
                    zae M = zae.M(mwa.class);
                    M.H = (hh7) obj2;
                    M.I = u42Var;
                    arrayList.add(M);
                    i2 += an.M(56.0f);
                }
                if (z2) {
                    arrayList.add(zae.p(4));
                    arrayList.add(zae.p(4));
                    arrayList.add(zae.p(4));
                    i2 += an.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    zae c = zae.c(i, R.drawable.arrow_more, oo6.M0(2131744895, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += an.M(50.0f);
                }
                this.i2.U();
                return i2;
            }
        }
        return 0;
    }

    public final void V0() {
        if (this.z2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.z2, true);
        }
        this.z2 = -1;
        this.s2 = "";
        this.t2 = false;
        this.X1.clear();
        this.u2 = false;
        this.v2 = false;
    }

    public final void W0() {
        if (this.q2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.q2, true);
        }
        this.q2 = -1;
        this.l2 = 0;
        this.W1.clear();
        this.n2 = false;
        this.o2 = false;
    }

    public final void X0() {
        String str;
        String str2 = wp7.w1(this.a).r4.W.f;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String str3 = this.A2;
        String str4 = this.k2;
        if (str4 == null) {
            str4 = "";
        }
        if (!TextUtils.equals(str3, str4)) {
            V0();
        }
        if (this.u2 || TextUtils.isEmpty(this.k2) || this.k2.length() < 3) {
            return;
        }
        if (this.X1.isEmpty() || this.t2) {
            TLRPC.User user = this.w2;
            if (user == null) {
                TLObject g2 = wp7.w1(this.a).g2(str2);
                user = g2 instanceof TLRPC.User ? (TLRPC.User) g2 : null;
                this.w2 = user;
            }
            byte b = 1;
            if (user == null) {
                if (this.x2 || this.y2) {
                    return;
                }
                this.x2 = true;
                wp7.w1(this.a).e2().a(str2, null, new sw9(this, (byte) 4));
                return;
            }
            this.u2 = true;
            TLRPC.User f = aee.h(this.a).f();
            n5d n5dVar = new n5d();
            n5dVar.bot = wp7.w1(this.a).u1(this.w2);
            n5dVar.peer = wp7.r1(f);
            if (this.X1.isEmpty() || (str = this.s2) == null) {
                str = "";
            }
            n5dVar.offset = str;
            String str5 = this.k2;
            String str6 = str5 != null ? str5 : "";
            this.A2 = str6;
            n5dVar.query = str6;
            this.z2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(n5dVar, new oc((byte) 0), new qia(this, b));
            this.i2.O(true);
        }
    }

    public final void Y0() {
        if (this.T1) {
            return;
        }
        String str = this.p2;
        String str2 = this.k2;
        if (str2 == null) {
            str2 = "";
        }
        if (!TextUtils.equals(str, str2)) {
            W0();
        }
        if (this.n2) {
            return;
        }
        ArrayList arrayList = this.W1;
        if (arrayList.isEmpty() || this.m2) {
            this.n2 = true;
            i9d i9dVar = new i9d();
            i9dVar.filter = new TLRPC.TL_inputMessagesFilterMusic();
            String str3 = this.k2;
            String str4 = str3 != null ? str3 : "";
            this.p2 = str4;
            i9dVar.q = str4;
            i9dVar.limit = 20;
            byte b = 0;
            if (arrayList.size() > 0) {
                hh7 hh7Var = (hh7) w50.g(1, arrayList);
                i9dVar.offset_id = hh7Var.i1();
                i9dVar.offset_rate = this.l2;
                i9dVar.offset_peer = wp7.w1(this.a).n1(hh7.F1(hh7Var.k.peer_id));
            } else {
                i9dVar.offset_rate = 0;
                i9dVar.offset_id = 0;
                i9dVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
            }
            this.q2 = ConnectionsManager.getInstance(this.a).sendRequest(i9dVar, new sia(this, b));
            this.i2.O(true);
        }
    }

    public final void a1() {
        float f = an.q.y;
        int i = 0;
        while (true) {
            pn9 pn9Var = this.m1;
            if (i >= pn9Var.getChildCount()) {
                break;
            }
            View childAt = pn9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.d2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.m, f));
        this.R1.a(f <= ((float) (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.m)), true);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.a4) {
            this.i2.O(true);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        if (this.j2 != null && MediaController.x().H(this.j2)) {
            MediaController.x().l(true, true, false, false);
        }
        this.j2 = null;
    }

    @Override // zw3
    public final int getObserverTag() {
        return this.S1;
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            ab5 ab5Var = this.g2;
            if (ab5Var != null) {
                ab5Var.a(fqd.u0(fqd.X5, this.K0));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.a).b(this, q28.a4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.a).n(this, q28.a4);
    }

    @Override // zw3
    public final void F(boolean z) {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    @Override // zw3
    public final void i(long j, long j2) {
    }

    @Override // zw3
    public final void n(long j, long j2) {
    }
}
