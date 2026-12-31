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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sbf implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sbf(PhotoViewer photoViewer, String str, ds6 ds6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = ds6Var;
        this.b = j;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ecf ecfVar = (ecf) obj4;
                z77 z77Var = (z77) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                fac facVar = z77Var.k;
                facVar.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                facVar.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    facVar.summarizedOpen = false;
                }
                ecfVar.getMessagesStorage().e2(j, z77Var.k);
                ws7.f(ecfVar.currentAccount).k(ws7.O1, z77Var, Boolean.TRUE);
                break;
            case 1:
                ((u92) obj4).n0((bf) obj3, (osd) obj2, this.b, (vh1) obj);
                break;
            case 2:
                ji3 ji3Var = (ji3) obj4;
                ii3 ii3Var = (ii3) obj2;
                ((bf) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    neb D = neb.D(ji3Var.i0.getParentActivity(), ji3Var.f);
                    D.R = j;
                    eeb eebVar = D.g1;
                    if (eebVar != null) {
                        eebVar.setDialogId(j);
                    }
                    D.Q = false;
                    D.R(jeb.c(ii3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((bf) obj3).dismiss();
                jl3 jl3Var = ((jk3) obj4).b;
                jl3Var.getMessagesController().e3(Long.valueOf(j), null, 32);
                dl3 dl3Var = jl3Var.H2;
                jl3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (dl3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(vi7.a(-j, 0L));
                    dl3Var.t(jl3Var, arrayList, null, false, jl3Var.O2, jl3Var.P2, jl3Var.Q2, null);
                    break;
                }
                break;
            case 4:
                ia4 ia4Var = (ia4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                jae jaeVar = new jae();
                jaeVar.msg_id = new ArrayList<>();
                int i = ia4Var.a;
                jaeVar.peer = gg7.w1(i).n1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    ha4 ha4Var = (ha4) arrayList2.get(i3);
                    uxb uxbVar = (uxb) arrayList3.get(i3);
                    if (uxbVar == null) {
                        arrayList4.add(ha4Var);
                        jaeVar.msg_id.add(Integer.valueOf(ha4Var.a));
                    } else {
                        ia4Var.d.remove(ha4Var);
                        yjf yjfVar = (yjf) hashMap.get(ha4Var);
                        if (yjfVar != null) {
                            yjfVar.a(uxbVar);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    ws7.f(i).k(ws7.H3, new Object[0]);
                }
                if (!jaeVar.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(jaeVar, new gv0((Object) ia4Var, (Object) jaeVar, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                r15 r15Var = (r15) obj3;
                t11 t11Var = (t11) obj;
                t11Var.d();
                r15Var.j1(j, new qv0(obj4, (Object) t11Var, obj2, (Object) r15Var, (byte) 11));
                break;
            case 6:
                gg7 gg7Var = (gg7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                i00 i00Var = (i00) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    gg7Var.T4.add(Long.valueOf(j));
                    gg7Var.X4(true);
                    if (T != null) {
                        j41.b0(T).P(R.raw.chats_infotip, pm.I2(pm.S2(rf6.M0(2131745097, null), -1, 2, new rh0(T, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    i00Var.run();
                    break;
                } else if (T != null) {
                    j41.b0(T).I(R.raw.error, rf6.M0(2131754296, null), rf6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                ds6 ds6Var = (ds6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (bitmap == null) {
                    pm.h3(new ef8(photoViewer, (byte) 18));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(pm.M(26.0f), pm.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        pm.h3(new fd7((Object) photoViewer, (Object) ds6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        pm.h3(new ef8(photoViewer, (byte) 19));
                        return;
                    }
                }
            case 8:
                zxa zxaVar = (zxa) obj4;
                zxaVar.e2.setLoading(false);
                z76 z76Var = new z76(26, zxaVar.a, zxaVar.K0, zxaVar.getContext(), new wv0(zxaVar, (byte) 14));
                z76Var.n1((vh1) obj);
                z76Var.m1((osd) obj3, true);
                z76Var.o1(j);
                iqb O0 = ((gg7) obj2).O0(Long.valueOf(-j));
                if (O0 != null) {
                    z76Var.K2 = new lo0(zxaVar, O0);
                }
                z76Var.show();
                break;
            case 9:
                t8b t8bVar = (t8b) obj4;
                yjf yjfVar2 = (yjf) obj3;
                gg7 gg7Var2 = (gg7) obj2;
                osd osdVar = (osd) obj;
                if (osdVar == null) {
                    yjfVar2.a(Boolean.FALSE);
                    break;
                } else {
                    e17 I0 = gg7Var2.I0();
                    long j2 = this.b;
                    I0.G(j2, osdVar, new sbf((Object) t8bVar, (Object) yjfVar2, j2, (Object) osdVar, (byte) 10));
                    yjfVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                t8b t8bVar2 = (t8b) obj4;
                yjf yjfVar3 = (yjf) obj3;
                osd osdVar2 = (osd) obj2;
                vh1 vh1Var = (vh1) obj;
                if (vh1Var == null) {
                    yjfVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e R = LaunchActivity.R();
                    ys9 ys9Var = t8bVar2.i(j) ? new ys9(t8bVar2, j, (byte) 7) : null;
                    int i4 = z76.Q2;
                    if (R != null && R.getContext() != null) {
                        z76 z76Var2 = new z76(18, R.getCurrentAccount(), R.getResourceProvider(), R.getContext(), R);
                        z76Var2.n1(vh1Var);
                        z76Var2.m1(osdVar2, true);
                        z76Var2.o1(j);
                        z76Var2.K2 = ys9Var;
                        z76Var2.show();
                    }
                    yjfVar3.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sbf(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ sbf(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ sbf(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
