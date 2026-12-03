// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pac implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pac(PhotoViewer photoViewer, String str, ks6 ks6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = ks6Var;
        this.b = j;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                yac yacVar = (yac) obj4;
                s87 s87Var = (s87) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = s87Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                yacVar.getMessagesStorage().Z1(j, s87Var.k);
                ds7.f(yacVar.currentAccount).k(ds7.M1, s87Var, Boolean.TRUE);
                break;
            case 1:
                ((ua2) obj4).g0((pd) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (xh1) obj);
                break;
            case 2:
                ni3 ni3Var = (ni3) obj4;
                mi3 mi3Var = (mi3) obj2;
                ((pd) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    nhb D = nhb.D(ni3Var.f0.getParentActivity(), ni3Var.f);
                    D.O = j;
                    dhb dhbVar = D.d1;
                    if (dhbVar != null) {
                        dhbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(ihb.c(mi3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((pd) obj3).dismiss();
                rl3 rl3Var = ((ok3) obj4).b;
                rl3Var.getMessagesController().b3(Long.valueOf(j), null, 32);
                ll3 ll3Var = rl3Var.E2;
                rl3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (ll3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(nj7.a(-j, 0L));
                    ll3Var.r(rl3Var, arrayList, null, false, rl3Var.L2, rl3Var.M2, rl3Var.N2, null);
                    break;
                }
                break;
            case 4:
                qa4 qa4Var = (qa4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = qa4Var.a;
                tL_getFactCheck.peer = yg7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    pa4 pa4Var = (pa4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(pa4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(pa4Var.a));
                    } else {
                        qa4Var.d.remove(pa4Var);
                        pic picVar = (pic) hashMap.get(pa4Var);
                        if (picVar != null) {
                            picVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    ds7.f(i).k(ds7.C3, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new yu0((Object) qa4Var, (Object) tL_getFactCheck, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                u05 u05Var = (u05) obj3;
                j11 j11Var = (j11) obj;
                j11Var.d();
                u05Var.f1(j, new iv0(obj4, (Object) j11Var, obj2, (Object) u05Var, (byte) 11));
                break;
            case 6:
                yg7 yg7Var = (yg7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                lz lzVar = (lz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    yg7Var.L4.add(Long.valueOf(j));
                    yg7Var.R4(true);
                    if (S != null) {
                        b41.b0(S).P(R.raw.chats_infotip, ol.E2(ol.O2(of6.M0(2131745289, null), -1, 2, new ax1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    lzVar.run();
                    break;
                } else if (S != null) {
                    b41.b0(S).I(R.raw.error, of6.M0(2131754296, null), of6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                ks6 ks6Var = (ks6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (bitmap == null) {
                    ol.d3(new ye8(photoViewer, (byte) 15));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(ol.M(26.0f), ol.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        ol.d3(new ge7((Object) photoViewer, (Object) ks6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        ol.d3(new ye8(photoViewer, (byte) 16));
                        return;
                    }
                }
            case 8:
                p0b p0bVar = (p0b) obj4;
                p0bVar.b2.setLoading(false);
                i86 i86Var = new i86(26, p0bVar.a, p0bVar.H0, p0bVar.getContext(), new ov0(p0bVar, (byte) 13));
                i86Var.m1((xh1) obj);
                i86Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                i86Var.n1(j);
                TLRPC.Chat M0 = ((yg7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    i86Var.H2 = new pn0(p0bVar, M0);
                }
                i86Var.show();
                break;
            case 9:
                wbb wbbVar = (wbb) obj4;
                pic picVar2 = (pic) obj3;
                yg7 yg7Var2 = (yg7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    picVar2.a(Boolean.FALSE);
                    break;
                } else {
                    yh1 G0 = yg7Var2.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new pac((Object) wbbVar, (Object) picVar2, j2, (Object) tL_premium_boostsStatus, (byte) 10));
                    picVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                wbb wbbVar2 = (wbb) obj4;
                pic picVar3 = (pic) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                xh1 xh1Var = (xh1) obj;
                if (xh1Var == null) {
                    picVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    gwa gwaVar = wbbVar2.i(j) ? new gwa(wbbVar2, j, (byte) 3) : null;
                    int i4 = i86.N2;
                    if (Q != null && Q.getContext() != null) {
                        i86 i86Var2 = new i86(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                        i86Var2.m1(xh1Var);
                        i86Var2.l1(tL_premium_boostsStatus2, true);
                        i86Var2.n1(j);
                        i86Var2.H2 = gwaVar;
                        i86Var2.show();
                    }
                    picVar3.a(Boolean.FALSE);
                    break;
                }
        }
    }

    public /* synthetic */ pac(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ pac(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ pac(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
