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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class p7e implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ p7e(PhotoViewer photoViewer, String str, f17 f17Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = f17Var;
        this.b = j;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                z7e z7eVar = (z7e) obj4;
                hh7 hh7Var = (hh7) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = hh7Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                z7eVar.getMessagesStorage().d2(j, hh7Var.k);
                q28.f(z7eVar.currentAccount).k(q28.O1, hh7Var, Boolean.TRUE);
                break;
            case 1:
                ((bd2) obj4).o0((df) obj3, (goc) obj2, this.b, (tj1) obj);
                break;
            case 2:
                wm3 wm3Var = (wm3) obj4;
                vm3 vm3Var = (vm3) obj2;
                ((df) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    nub D = nub.D(wm3Var.i0.getParentActivity(), wm3Var.f);
                    D.R = j;
                    dub dubVar = D.g1;
                    if (dubVar != null) {
                        dubVar.setDialogId(j);
                    }
                    D.Q = false;
                    D.R(iub.c(vm3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((df) obj3).dismiss();
                yp3 yp3Var = ((vo3) obj4).b;
                yp3Var.getMessagesController().g3(Long.valueOf(j), null, 32);
                sp3 sp3Var = yp3Var.H2;
                yp3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (sp3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ls7.a(-j, 0L));
                    sp3Var.s(yp3Var, arrayList, null, false, yp3Var.O2, yp3Var.P2, yp3Var.Q2, null);
                    break;
                }
                break;
            case 4:
                xf4 xf4Var = (xf4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                e5d e5dVar = new e5d();
                e5dVar.msg_id = new ArrayList<>();
                int i = xf4Var.a;
                e5dVar.peer = wp7.w1(i).n1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    wf4 wf4Var = (wf4) arrayList2.get(i3);
                    v1c v1cVar = (v1c) arrayList3.get(i3);
                    if (v1cVar == null) {
                        arrayList4.add(wf4Var);
                        e5dVar.msg_id.add(Integer.valueOf(wf4Var.a));
                    } else {
                        xf4Var.d.remove(wf4Var);
                        ege egeVar = (ege) hashMap.get(wf4Var);
                        if (egeVar != null) {
                            egeVar.a(v1cVar);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    q28.f(i).k(q28.H3, new Object[0]);
                }
                if (!e5dVar.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(e5dVar, new rw0((Object) xf4Var, (Object) e5dVar, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                k85 k85Var = (k85) obj3;
                e31 e31Var = (e31) obj;
                e31Var.d();
                k85Var.j1(j, new bx0(obj4, (Object) e31Var, obj2, (Object) k85Var, (byte) 11));
                break;
            case 6:
                wp7 wp7Var = (wp7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                b10 b10Var = (b10) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    wp7Var.T4.add(Long.valueOf(j));
                    wp7Var.Z4(true);
                    if (T != null) {
                        w51.b0(T).P(R.raw.chats_infotip, an.I2(an.S2(oo6.M0(2131745130, null), -1, 2, new qi0(T, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    b10Var.run();
                    break;
                } else if (T != null) {
                    w51.b0(T).I(R.raw.error, oo6.M0(2131754296, null), oo6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                f17 f17Var = (f17) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (bitmap == null) {
                    an.h3(new qp8(photoViewer, (byte) 15));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(an.M(26.0f), an.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        an.h3(new fn7((Object) photoViewer, (Object) f17Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        an.h3(new qp8(photoViewer, (byte) 16));
                        return;
                    }
                }
            case 8:
                hdb hdbVar = (hdb) obj4;
                hdbVar.e2.setLoading(false);
                ih6 ih6Var = new ih6(26, hdbVar.a, hdbVar.K0, hdbVar.getContext(), new hx0(hdbVar, (byte) 14));
                ih6Var.n1((tj1) obj);
                ih6Var.m1((goc) obj3, true);
                ih6Var.o1(j);
                TLRPC.Chat O0 = ((wp7) obj2).O0(Long.valueOf(-j));
                if (O0 != null) {
                    ih6Var.K2 = new np0(hdbVar, O0);
                }
                ih6Var.show();
                break;
            case 9:
                nob nobVar = (nob) obj4;
                ege egeVar2 = (ege) obj3;
                wp7 wp7Var2 = (wp7) obj2;
                goc gocVar = (goc) obj;
                if (gocVar == null) {
                    egeVar2.a(Boolean.FALSE);
                    break;
                } else {
                    uj1 I0 = wp7Var2.I0();
                    long j2 = this.b;
                    I0.b(j2, gocVar, new p7e((Object) nobVar, (Object) egeVar2, j2, (Object) gocVar, (byte) 10));
                    egeVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                nob nobVar2 = (nob) obj4;
                ege egeVar3 = (ege) obj3;
                goc gocVar2 = (goc) obj2;
                tj1 tj1Var = (tj1) obj;
                if (tj1Var == null) {
                    egeVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e R = LaunchActivity.R();
                    f6a f6aVar = nobVar2.i(j) ? new f6a(nobVar2, j, (byte) 6) : null;
                    int i4 = ih6.Q2;
                    if (R != null && R.getContext() != null) {
                        ih6 ih6Var2 = new ih6(18, R.getCurrentAccount(), R.getResourceProvider(), R.getContext(), R);
                        ih6Var2.n1(tj1Var);
                        ih6Var2.m1(gocVar2, true);
                        ih6Var2.o1(j);
                        ih6Var2.K2 = f6aVar;
                        ih6Var2.show();
                    }
                    egeVar3.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ p7e(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ p7e(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ p7e(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
