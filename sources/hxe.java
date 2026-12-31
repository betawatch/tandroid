// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hxe extends qb9 {
    public final Context c;
    public final ArrayList d;
    public final boolean e;
    public final /* synthetic */ kxe f;

    public hxe(kxe kxeVar, Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j;
        int i18;
        ps0 ps0Var;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        this.f = kxeVar;
        byte b = kxeVar.b;
        boolean z = b == 0 && Utilities.b.nextInt(100) <= 1;
        this.e = z;
        this.c = context;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i27 = currentTimeMillis - 3600;
        if (b == 2) {
            if (kxeVar.O1 >= 0) {
                thc thcVar = new thc();
                if (kxeVar.G1 instanceof g5g) {
                    thcVar.message = rf6.M0(2131753701, null);
                } else {
                    thcVar.message = rf6.M0(2131753693, null);
                }
                thcVar.date = currentTimeMillis - 3540;
                thcVar.dialog_id = 1L;
                thcVar.flags = ws7.h4;
                thcVar.id = 1;
                thcVar.media = new vfc();
                thcVar.out = true;
                wnc wncVar = new wnc();
                thcVar.from_id = wncVar;
                i24 = ((e) kxeVar).currentAccount;
                wncVar.user_id = zhf.h(i24).e();
                wnc wncVar2 = new wnc();
                thcVar.peer_id = wncVar2;
                i25 = ((e) kxeVar).currentAccount;
                wncVar2.user_id = zhf.h(i25).e();
                i26 = ((e) kxeVar).currentAccount;
                ps0 ps0Var2 = new ps0(i26, (fac) thcVar, true, false, (byte) 10);
                ps0Var2.T = 1L;
                ps0Var2.S1 = false;
                arrayList.add(ps0Var2);
            }
            thc thcVar2 = new thc();
            iqb O0 = kxeVar.O1 < 0 ? kxeVar.getMessagesController().O0(Long.valueOf(-kxeVar.O1)) : null;
            if (O0 != null) {
                thcVar2.message = rf6.M0(2131752392, null);
                thc thcVar3 = new thc();
                thcVar3.message = rf6.M0(2131752390, null);
                iqb iqbVar = O0;
                i23 = ((e) kxeVar).currentAccount;
                j = 0;
                ps0 ps0Var3 = new ps0(i23, (fac) thcVar3, true, false, (byte) 11);
                snc sncVar = new snc();
                thcVar2.from_id = sncVar;
                sncVar.channel_id = iqbVar.id;
                snc sncVar2 = new snc();
                thcVar2.peer_id = sncVar2;
                sncVar2.channel_id = iqbVar.id;
                ps0Var = ps0Var3;
            } else {
                j = 0;
                if (kxeVar.O1 != 0) {
                    thcVar2.message = rf6.M0(2131753700, null);
                } else if (kxeVar.G1 instanceof g5g) {
                    thcVar2.message = rf6.M0(2131753702, null);
                } else {
                    thcVar2.message = rf6.M0(2131753694, null);
                }
                thcVar2.from_id = new wnc();
                wnc wncVar3 = new wnc();
                thcVar2.peer_id = wncVar3;
                i18 = ((e) kxeVar).currentAccount;
                wncVar3.user_id = zhf.h(i18).e();
                ps0Var = null;
            }
            int i28 = currentTimeMillis - 3540;
            thcVar2.date = i28;
            thcVar2.dialog_id = 1L;
            thcVar2.flags = ws7.n4;
            thcVar2.id = 1;
            thcVar2.media = new vfc();
            thcVar2.out = false;
            i19 = ((e) kxeVar).currentAccount;
            ps0 ps0Var4 = new ps0(i19, (fac) thcVar2, (z77) ps0Var, true, false);
            if (ps0Var != null) {
                ps0Var4.D0 = rf6.M0(2131752391, null);
            }
            ps0Var4.T = 1L;
            ps0Var4.S1 = false;
            arrayList.add(ps0Var4);
            if (kxeVar.O1 == j || kxeVar.v0 != null) {
                return;
            }
            s8d b2 = kxeVar.getMessagesController().b2(Long.valueOf(kxeVar.O1));
            thc thcVar4 = new thc();
            thcVar4.message = "";
            i20 = ((e) kxeVar).currentAccount;
            z77 z77Var = new z77(i20, thcVar4, true, false);
            z77Var.T = 1L;
            z77Var.U = na2.f;
            arrayList.add(z77Var);
            thc thcVar5 = new thc();
            if (b2 != null) {
                thcVar5.message = rf6.a0(null, null, 2131752167, iif.k(b2, true));
            } else {
                thcVar5.message = rf6.M0(2131752393, null);
            }
            thcVar5.date = i28;
            thcVar5.dialog_id = 1L;
            thcVar5.flags = ws7.n4;
            thcVar5.from_id = new wnc();
            thcVar5.id = 1;
            thcVar5.media = new vfc();
            thcVar5.out = false;
            wnc wncVar4 = new wnc();
            thcVar5.peer_id = wncVar4;
            i21 = ((e) kxeVar).currentAccount;
            wncVar4.user_id = zhf.h(i21).e();
            i22 = ((e) kxeVar).currentAccount;
            z77 z77Var2 = new z77(i22, thcVar5, true, false);
            z77Var2.T = 1L;
            z77Var2.S1 = false;
            z77Var2.U = na2.b;
            arrayList.add(z77Var2);
            return;
        }
        if (b == 1) {
            thc thcVar6 = new thc();
            rfc rfcVar = new rfc();
            thcVar6.media = rfcVar;
            rfcVar.document = new TLRPC.TL_document();
            TLRPC.Document document = thcVar6.media.document;
            document.mime_type = "audio/mp3";
            document.file_reference = new byte[0];
            document.id = -2147483648L;
            document.size = 2621440L;
            document.dc_id = TLObject.FLAG_31;
            mvb mvbVar = new mvb();
            mvbVar.file_name = rf6.M0(2131747854, null).concat(".mp3");
            thcVar6.media.document.attributes.add(mvbVar);
            int i29 = currentTimeMillis - 3540;
            thcVar6.date = i29;
            thcVar6.dialog_id = 1L;
            thcVar6.flags = ws7.h4;
            wnc wncVar5 = new wnc();
            thcVar6.from_id = wncVar5;
            wncVar5.user_id = zhf.h(zhf.w0).e();
            thcVar6.id = 1;
            thcVar6.out = true;
            wnc wncVar6 = new wnc();
            thcVar6.peer_id = wncVar6;
            wncVar6.user_id = 0L;
            z77 z77Var3 = new z77(zhf.w0, thcVar6, true, false);
            boolean z2 = n21.a;
            thc thcVar7 = new thc();
            String M0 = rf6.M0(2131747857, null);
            StringBuilder sb = new StringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1) {
                sb.replace(lastIndexOf, lastIndexOf + 1, "");
                sb.replace(indexOf, indexOf + 1, "");
                bfc bfcVar = new bfc();
                bfcVar.offset = indexOf;
                bfcVar.length = (lastIndexOf - indexOf) - 1;
                bfcVar.url = "https://telegram.org";
                thcVar7.entities.add(bfcVar);
            }
            thcVar7.message = sb.toString();
            thcVar7.date = currentTimeMillis - 2640;
            thcVar7.dialog_id = 1L;
            thcVar7.flags = ws7.h4;
            wnc wncVar7 = new wnc();
            thcVar7.from_id = wncVar7;
            wncVar7.user_id = zhf.h(zhf.w0).e();
            thcVar7.id = 1;
            thcVar7.media = new vfc();
            thcVar7.out = true;
            wnc wncVar8 = new wnc();
            thcVar7.peer_id = wncVar8;
            wncVar8.user_id = 0L;
            z77 z77Var4 = new z77(zhf.w0, thcVar7, true, false);
            z77Var4.S1 = false;
            z77Var4.T = 1L;
            arrayList.add(z77Var4);
            thc thcVar8 = new thc();
            thcVar8.message = rf6.M0(2131747858, null);
            thcVar8.date = i29;
            thcVar8.dialog_id = 1L;
            thcVar8.flags = ws7.n4;
            thcVar8.from_id = new wnc();
            thcVar8.id = 1;
            jhc jhcVar = new jhc();
            thcVar8.reply_to = jhcVar;
            jhcVar.flags |= 16;
            jhcVar.reply_to_msg_id = 5;
            thcVar8.media = new vfc();
            thcVar8.out = false;
            wnc wncVar9 = new wnc();
            thcVar8.peer_id = wncVar9;
            wncVar9.user_id = zhf.h(zhf.w0).e();
            z77 z77Var5 = new z77(zhf.w0, thcVar8, true, false);
            z77Var5.D0 = rf6.M0(2131747856, null);
            z77Var4.D0 = "Test User";
            z77Var5.T = 1L;
            z77Var5.S1 = false;
            z77Var5.C = z77Var3;
            z77Var4.C = z77Var5;
            arrayList.add(z77Var5);
            arrayList.add(z77Var3);
            thc thcVar9 = new thc();
            thcVar9.date = currentTimeMillis - 3480;
            thcVar9.dialog_id = 1L;
            thcVar9.flags = ws7.h4;
            thcVar9.out = false;
            thcVar9.from_id = new wnc();
            thcVar9.id = 1;
            rfc rfcVar2 = new rfc();
            thcVar9.media = rfcVar2;
            rfcVar2.flags |= 3;
            rfcVar2.document = new TLRPC.TL_document();
            TLRPC.Document document2 = thcVar9.media.document;
            document2.mime_type = "audio/ogg";
            document2.file_reference = new byte[0];
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            tL_documentAttributeAudio.flags = 1028;
            tL_documentAttributeAudio.duration = 3.0d;
            tL_documentAttributeAudio.voice = true;
            tL_documentAttributeAudio.waveform = new byte[]{0, 4, 17, -50, -93, 86, -103, -45, -12, -26, 63, -25, -3, 109, -114, -54, -4, -1, -1, -1, -1, -29, -1, -1, -25, -1, -1, -97, -43, 57, -57, -108, 1, -91, -4, -47, 21, 99, 10, 97, 43, 45, 115, -112, -77, 51, -63, 66, 40, 34, -122, -116, 48, -124, 16, 66, -120, 16, 68, 16, 33, 4, 1};
            thcVar9.media.document.attributes.add(tL_documentAttributeAudio);
            thcVar9.out = true;
            wnc wncVar10 = new wnc();
            thcVar9.peer_id = wncVar10;
            wncVar10.user_id = 0L;
            i17 = ((e) kxeVar).currentAccount;
            z77 z77Var6 = new z77(i17, thcVar9, true, false);
            z77Var6.i0 = 1;
            z77Var6.b0 = 0.3f;
            z77Var6.E0 = true;
            arrayList.add(z77Var6);
            return;
        }
        if (z) {
            ead eadVar = new ead();
            eadVar.id = 2147483647L;
            eadVar.first_name = "Me";
            ead eadVar2 = new ead();
            eadVar2.id = 2147483646L;
            eadVar2.first_name = "Serj";
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(eadVar);
            arrayList2.add(eadVar2);
            i13 = ((e) kxeVar).currentAccount;
            gg7.w1(i13).o4(arrayList2, true);
            thc thcVar10 = new thc();
            thcVar10.message = "Guess why Half-Life 3 was never released.";
            int i30 = currentTimeMillis - 2640;
            thcVar10.date = i30;
            thcVar10.dialog_id = -1L;
            thcVar10.flags = ws7.h4;
            thcVar10.id = 2147483646;
            thcVar10.media = new vfc();
            thcVar10.out = false;
            unc uncVar = new unc();
            thcVar10.peer_id = uncVar;
            uncVar.chat_id = 1L;
            wnc wncVar11 = new wnc();
            thcVar10.from_id = wncVar11;
            wncVar11.user_id = eadVar2.id;
            i14 = ((e) kxeVar).currentAccount;
            arrayList.add(new z77(i14, thcVar10, true, false));
            thc thcVar11 = new thc();
            thcVar11.message = "No.\nAnd every unnecessary ping of the dev delays the release for 10 days.\nEvery request for ETA delays the release for 2 weeks.";
            thcVar11.date = i30;
            thcVar11.dialog_id = -1L;
            thcVar11.flags = ws7.h4;
            thcVar11.id = 1;
            thcVar11.media = new vfc();
            thcVar11.out = false;
            unc uncVar2 = new unc();
            thcVar11.peer_id = uncVar2;
            uncVar2.chat_id = 1L;
            wnc wncVar12 = new wnc();
            thcVar11.from_id = wncVar12;
            wncVar12.user_id = eadVar2.id;
            i15 = ((e) kxeVar).currentAccount;
            arrayList.add(new z77(i15, thcVar11, true, false));
            thc thcVar12 = new thc();
            thcVar12.message = "Is source code for Android coming anytime soon?";
            thcVar12.date = currentTimeMillis - 3000;
            thcVar12.dialog_id = -1L;
            thcVar12.flags = ws7.h4;
            thcVar12.id = 1;
            thcVar12.media = new vfc();
            thcVar12.out = false;
            unc uncVar3 = new unc();
            thcVar12.peer_id = uncVar3;
            uncVar3.chat_id = 1L;
            wnc wncVar13 = new wnc();
            thcVar12.from_id = wncVar13;
            wncVar13.user_id = eadVar.id;
            i16 = ((e) kxeVar).currentAccount;
            arrayList.add(new z77(i16, thcVar12, true, false));
            return;
        }
        thc thcVar13 = new thc();
        thcVar13.message = rf6.M0(2131743568, null);
        int i31 = currentTimeMillis - 3540;
        thcVar13.date = i31;
        thcVar13.dialog_id = 1L;
        thcVar13.flags = ws7.h4;
        wnc wncVar14 = new wnc();
        thcVar13.from_id = wncVar14;
        i = ((e) kxeVar).currentAccount;
        wncVar14.user_id = zhf.h(i).e();
        thcVar13.id = 1;
        thcVar13.media = new vfc();
        thcVar13.out = true;
        wnc wncVar15 = new wnc();
        thcVar13.peer_id = wncVar15;
        wncVar15.user_id = 0L;
        i2 = ((e) kxeVar).currentAccount;
        z77 z77Var7 = new z77(i2, thcVar13, true, false);
        thc thcVar14 = new thc();
        thcVar14.message = rf6.M0(2131743567, null);
        thcVar14.date = currentTimeMillis - 2640;
        thcVar14.dialog_id = 1L;
        thcVar14.flags = ws7.h4;
        wnc wncVar16 = new wnc();
        thcVar14.from_id = wncVar16;
        i3 = ((e) kxeVar).currentAccount;
        wncVar16.user_id = zhf.h(i3).e();
        thcVar14.id = 1;
        thcVar14.media = new vfc();
        thcVar14.out = true;
        wnc wncVar17 = new wnc();
        thcVar14.peer_id = wncVar17;
        wncVar17.user_id = 0L;
        i4 = ((e) kxeVar).currentAccount;
        arrayList.add(new z77(i4, thcVar14, true, false));
        thc thcVar15 = new thc();
        thcVar15.date = currentTimeMillis - 3470;
        thcVar15.dialog_id = 1L;
        thcVar15.flags = ws7.h4;
        thcVar15.from_id = new wnc();
        thcVar15.id = 5;
        rfc rfcVar3 = new rfc();
        thcVar15.media = rfcVar3;
        rfcVar3.flags |= 3;
        rfcVar3.document = new TLRPC.TL_document();
        TLRPC.Document document3 = thcVar15.media.document;
        document3.mime_type = "audio/mp4";
        document3.file_reference = new byte[0];
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
        tL_documentAttributeAudio2.duration = 243.0d;
        tL_documentAttributeAudio2.performer = rf6.M0(2131743563, null);
        tL_documentAttributeAudio2.title = rf6.M0(2131743562, null);
        thcVar15.media.document.attributes.add(tL_documentAttributeAudio2);
        thcVar15.out = false;
        wnc wncVar18 = new wnc();
        thcVar15.peer_id = wncVar18;
        i5 = ((e) kxeVar).currentAccount;
        wncVar18.user_id = zhf.h(i5).e();
        i6 = ((e) kxeVar).currentAccount;
        arrayList.add(new z77(i6, thcVar15, true, false));
        thc thcVar16 = new thc();
        thcVar16.message = rf6.M0(2131743566, null);
        thcVar16.date = i31;
        thcVar16.dialog_id = 1L;
        thcVar16.flags = ws7.n4;
        thcVar16.from_id = new wnc();
        thcVar16.id = 1;
        jhc jhcVar2 = new jhc();
        thcVar16.reply_to = jhcVar2;
        jhcVar2.flags |= 16;
        jhcVar2.reply_to_msg_id = 5;
        thcVar16.media = new vfc();
        thcVar16.out = false;
        wnc wncVar19 = new wnc();
        thcVar16.peer_id = wncVar19;
        i7 = ((e) kxeVar).currentAccount;
        wncVar19.user_id = zhf.h(i7).e();
        i8 = ((e) kxeVar).currentAccount;
        z77 z77Var8 = new z77(i8, thcVar16, true, false);
        z77Var8.D0 = rf6.M0(2131743565, null);
        z77Var8.C = z77Var7;
        arrayList.add(z77Var8);
        thc thcVar17 = new thc();
        thcVar17.date = currentTimeMillis - 3480;
        thcVar17.dialog_id = 1L;
        thcVar17.flags = ws7.h4;
        wnc wncVar20 = new wnc();
        thcVar17.from_id = wncVar20;
        i9 = ((e) kxeVar).currentAccount;
        wncVar20.user_id = zhf.h(i9).e();
        thcVar17.id = 1;
        rfc rfcVar4 = new rfc();
        thcVar17.media = rfcVar4;
        rfcVar4.flags |= 3;
        rfcVar4.document = new TLRPC.TL_document();
        TLRPC.Document document4 = thcVar17.media.document;
        document4.mime_type = "audio/ogg";
        document4.file_reference = new byte[0];
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio3 = new TLRPC.TL_documentAttributeAudio();
        tL_documentAttributeAudio3.flags = 1028;
        tL_documentAttributeAudio3.duration = 3.0d;
        tL_documentAttributeAudio3.voice = true;
        tL_documentAttributeAudio3.waveform = new byte[]{0, 4, 17, -50, -93, 86, -103, -45, -12, -26, 63, -25, -3, 109, -114, -54, -4, -1, -1, -1, -1, -29, -1, -1, -25, -1, -1, -97, -43, 57, -57, -108, 1, -91, -4, -47, 21, 99, 10, 97, 43, 45, 115, -112, -77, 51, -63, 66, 40, 34, -122, -116, 48, -124, 16, 66, -120, 16, 68, 16, 33, 4, 1};
        thcVar17.media.document.attributes.add(tL_documentAttributeAudio3);
        thcVar17.out = true;
        wnc wncVar21 = new wnc();
        thcVar17.peer_id = wncVar21;
        wncVar21.user_id = 0L;
        i10 = ((e) kxeVar).currentAccount;
        z77 z77Var9 = new z77(i10, thcVar17, true, false);
        z77Var9.i0 = 1;
        z77Var9.b0 = 0.3f;
        z77Var9.E0 = true;
        arrayList.add(z77Var9);
        arrayList.add(z77Var7);
        thc thcVar18 = new thc();
        thcVar18.date = currentTimeMillis - 3590;
        thcVar18.dialog_id = 1L;
        thcVar18.flags = ws7.f4;
        thcVar18.from_id = new wnc();
        thcVar18.id = 1;
        fgc fgcVar = new fgc();
        thcVar18.media = fgcVar;
        fgcVar.flags |= 3;
        fgcVar.photo = new TLRPC.TL_photo();
        TLRPC.Photo photo = thcVar18.media.photo;
        photo.file_reference = new byte[0];
        photo.has_stickers = false;
        photo.id = 1L;
        photo.access_hash = 0L;
        photo.date = i27;
        TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
        tL_photoSize.size = 0;
        tL_photoSize.w = 500;
        tL_photoSize.h = ws7.Y4;
        tL_photoSize.type = "s";
        tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
        thcVar18.media.photo.sizes.add(tL_photoSize);
        thcVar18.message = rf6.M0(2131743564, null);
        thcVar18.out = false;
        wnc wncVar22 = new wnc();
        thcVar18.peer_id = wncVar22;
        i11 = ((e) kxeVar).currentAccount;
        wncVar22.user_id = zhf.h(i11).e();
        i12 = ((e) kxeVar).currentAccount;
        z77 z77Var10 = new z77(i12, thcVar18, true, false);
        z77Var10.E0 = true;
        arrayList.add(z77Var10);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final boolean E() {
        kxe kxeVar = this.f;
        byte b = kxeVar.b;
        if (kxeVar.E0 == null || b != 1 || kxeVar.n != 3 || kxeVar.w.g == 0) {
            if (kxeVar.D0 == null) {
                return false;
            }
            if (b != 2 && (b != 1 || kxeVar.n != 2)) {
                return false;
            }
        }
        return true;
    }

    @Override // vb9
    public final int b() {
        int size = this.d.size();
        return E() ? size + 1 : size;
    }

    @Override // vb9
    public final int d(int i) {
        if (E()) {
            if (i == 0) {
                if (this.f.n == 3) {
                    na2 na2Var = na2.a;
                    return 11;
                }
                na2 na2Var2 = na2.a;
                return 10;
            }
            i--;
        }
        if (i >= 0) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                return na2.c((z77) arrayList.get(i)).ordinal();
            }
        }
        na2 na2Var3 = na2.a;
        return 11;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        boolean z2;
        na2 na2Var = na2.P[rc9Var.f];
        if (na2Var == na2.w || na2Var == na2.x) {
            return;
        }
        if (E()) {
            i--;
        }
        ArrayList arrayList = this.d;
        z77 z77Var = (z77) arrayList.get(i);
        View view = rc9Var.a;
        boolean z3 = view instanceof hc2;
        kxe kxeVar = this.f;
        if (!z3) {
            if (view instanceof wl1) {
                wl1 wl1Var = (wl1) view;
                wl1Var.setMessageObject(z77Var);
                wl1Var.setAlpha(1.0f);
                kxeVar.f1();
                return;
            }
            return;
        }
        hc2 hc2Var = (hc2) view;
        hc2Var.l6 = false;
        int i2 = i - 1;
        int d = d(i2);
        int i3 = i + 1;
        int d2 = d(i3);
        if (!(z77Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == rc9Var.f) {
            z77 z77Var2 = (z77) arrayList.get(i2);
            if (z77Var2.c4() == z77Var.c4() && Math.abs(z77Var2.k.date - z77Var.k.date) <= 300) {
                z = true;
                if (d2 == rc9Var.f || i3 >= arrayList.size()) {
                    z2 = false;
                } else {
                    z77 z77Var3 = (z77) arrayList.get(i3);
                    z2 = !(z77Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && z77Var3.c4() == z77Var.c4() && Math.abs(z77Var3.k.date - z77Var.k.date) <= 300;
                }
                hc2Var.l6 = !this.e || kxeVar.O1 < 0;
                hc2Var.setFullyDraw(true);
                hc2Var.O3(z77Var, null, z, z2, false);
            }
        }
        z = false;
        if (d2 == rc9Var.f) {
        }
        z2 = false;
        hc2Var.l6 = !this.e || kxeVar.O1 < 0;
        hc2Var.setFullyDraw(true);
        hc2Var.O3(z77Var, null, z, z2, false);
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        yi8 yi8Var;
        View view;
        int i2;
        na2 na2Var = na2.P[i];
        na2 na2Var2 = na2.a;
        kxe kxeVar = this.f;
        if (na2Var == na2Var2) {
            i2 = ((e) kxeVar).currentAccount;
            hc2 hc2Var = new hc2(this.c, i2, false, null, new xe(this, (byte) 4));
            hc2Var.setDelegate(new yj2((byte) 29));
            view = hc2Var;
        } else {
            boolean b = na2Var.b();
            Context context = this.c;
            if (b) {
                wl1 y = wl1.y(context, na2Var, false, kxeVar.a);
                y.setDelegate(new bj5((byte) 29));
                view = y;
            } else {
                if (na2Var == na2.w) {
                    if (kxeVar.D0.getParent() != null) {
                        ((ViewGroup) kxeVar.D0.getParent()).removeView(kxeVar.D0);
                    }
                    yi8Var = new yi8(context, (byte) 20);
                    yi8Var.addView(kxeVar.D0, g2i.e(-1, 76, 17));
                } else if (na2Var == na2.f) {
                    view = new b72(kxeVar.getParentActivity(), (byte) 29);
                } else {
                    if (kxeVar.E0.getParent() != null) {
                        ((ViewGroup) kxeVar.E0.getParent()).removeView(kxeVar.E0);
                    }
                    yi8Var = new yi8(context, (byte) 21);
                    yi8Var.addView(kxeVar.E0, g2i.e(-1, 76, 17));
                }
                view = yi8Var;
            }
        }
        return zo6.j(view, view, -1, -2);
    }
}
