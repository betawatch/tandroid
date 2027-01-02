// default package

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(int i, n57 n57Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = n57Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        byte b2 = 2;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((xjf) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((l) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((gg2) view).c(z, true);
                break;
            case 3:
                ((ku1) obj).w8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                f12 f12Var = ((ChatAttachAlertPhotoLayout) obj).d;
                f12Var.j2.getActionBarMenuOnItemClick().b(i2);
                f12Var.k2.x(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                w24 w24Var = (w24) obj;
                if (w24Var.n != null && i2 != w24Var.s) {
                    zef zefVar = w24Var.r;
                    if (zefVar != null) {
                        zefVar.A = i2;
                    }
                    w24Var.b(i2, true);
                    w24Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((q94) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ta4 ta4Var = (ta4) obj;
                ra4 ra4Var = ta4Var.O;
                if (ra4Var != null && i2 < ra4Var.l.size()) {
                    ((na4) ta4Var.O.l.get(i2)).getClass();
                    ((na4) ta4Var.O.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((ya5) obj).k1.x(i2, true);
                break;
            case 10:
                ya5 ya5Var = (ya5) ((uw) obj).d;
                ya5Var.z0(i2);
                ya5Var.dismiss();
                break;
            case 11:
                dl6 dl6Var = (dl6) obj;
                if (!dl6Var.c.s() && !dl6Var.c.L) {
                    int v0 = dl6Var.v0(i2);
                    if (dl6Var.c.getCurrentPosition() == v0) {
                        Object u0 = dl6Var.u0();
                        if (u0 instanceof cl6) {
                            ((cl6) u0).x();
                            break;
                        }
                    } else {
                        dl6Var.C0(v0, true);
                        dl6Var.c.E(v0);
                        break;
                    }
                }
                break;
            case 12:
                ((do6) obj).V.m1(i2 + 8);
                break;
            case 13:
                b8b b8bVar = (b8b) obj;
                boolean contains = b8bVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = b8bVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    b8bVar.e.remove(Integer.valueOf(i2));
                }
                pm.e0(b8bVar.b, new w57(b8bVar, (byte) 3));
                break;
            case 14:
                ((eo7) obj).E1(i2);
                break;
            case 15:
                ly7 ly7Var = (ly7) obj;
                if (ly7Var.e.getAdapter() instanceof d14) {
                    d24 d24Var = ((d14) ly7Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !d24Var.A1) {
                        if (i2 == 0 && d24Var.z1) {
                            d24Var.O(true, true, false);
                            break;
                        }
                    } else {
                        d24Var.O(true, false, i2 == 1);
                        break;
                    }
                }
                ly7Var.e.x(i2, false);
                break;
            case 16:
                ja8 ja8Var = (ja8) obj;
                o8 o8Var = ja8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    ja8Var.O.d(true);
                }
                if (i2 == 0) {
                    sk.J(ja8Var.getParentActivity(), ja8Var.L.a(), new fa8(ja8Var, (byte) 4));
                    break;
                } else {
                    ja8Var.g0(ja8Var.b, ja8Var.c, true, 0);
                    ja8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                wb8 wb8Var = (wb8) obj;
                o8 o8Var2 = wb8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    wb8Var.q0.d(true);
                }
                if (i2 == 0) {
                    sk.J(wb8Var.getParentActivity(), wb8Var.Y.a(), new pb8(wb8Var, b2));
                    break;
                } else {
                    wb8Var.r0(0, true);
                    break;
                }
                break;
            case 18:
                n57 n57Var = (n57) obj;
                int i3 = PopupNotificationActivity.f0;
                v7c v7cVar = (v7c) view.getTag();
                if (v7cVar != null) {
                    pm.h3(new o87((Object) u6a.B(i2), n57.E0(n57Var.k), n57Var.j1(), (Object) ovd.a(v7cVar), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((zp8) obj).b.x(i2, true);
                break;
            case 20:
                gtf gtfVar = (gtf) obj;
                if (gtfVar.b0 == null && view.getAlpha() != 0.0f) {
                    gtfVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i2 == 0) {
                    as8 as8Var = profileActivity.R;
                    if (!as8Var.r1) {
                        if (yga.A0(as8Var.getClosestTab())) {
                            as8 as8Var2 = profileActivity.R;
                            profileActivity.R.b1(as8Var2.z1(as8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().p5()) {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            e9b D = e9b.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new os8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new gn8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (yga.A0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    as8 as8Var3 = profileActivity.R;
                    int z1 = as8Var3.z1(as8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(z1, a);
                    k71 k71Var = profileActivity.M5;
                    if (k71Var != null) {
                        k71Var.run();
                        profileActivity.M5 = null;
                    }
                    w31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<n57> actionModeSelected = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            i0d i0dVar = actionModeSelected.valueAt(i4).l;
                            if (i0dVar != null) {
                                arrayList2.add(i0dVar);
                            }
                        }
                    }
                    profileActivity.R.E(false);
                    if (!arrayList2.isEmpty()) {
                        o87 o87Var = new o87((Object) profileActivity, a, z1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(z1, a, arrayList2);
                        d41.b0(profileActivity).K(R.raw.chats_archived, pm.X2(md6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), md6.M0(2131743236, null), o87Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    k71 k71Var2 = profileActivity.M5;
                    if (k71Var2 != null) {
                        k71Var2.run();
                        profileActivity.M5 = null;
                    }
                    w31.e();
                    boolean z3 = profileActivity.R.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<n57> actionModeSelected2 = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        i = 0;
                        for (int i5 = 0; i5 < actionModeSelected2.size(); i5++) {
                            i0d i0dVar2 = actionModeSelected2.valueAt(i5).l;
                            if (i0dVar2 != null) {
                                arrayList3.add(i0dVar2);
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    profileActivity.R.E(false);
                    if (z3) {
                        profileActivity.R.m1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            i0d i0dVar3 = (i0d) arrayList3.get(i6);
                            zArr2[i6] = i0dVar3.pinned;
                            i0dVar3.pinned = z3;
                        }
                        profileActivity.getMessagesController().S1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.M5 = new k71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        sa7 sa7Var = new sa7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? d41.b0(profileActivity).L(R.raw.contact_check, md6.G(i, "StorySavedTitle", new Object[0]), md6.M0(2131743845, null), md6.M0(2131743236, null), sa7Var).j() : d41.b0(profileActivity).J(R.raw.chats_archived, md6.G(i, "StoryArchived", new Object[0]), md6.M0(2131743236, null), 5000, false, sa7Var).j()).w = new xo8(profileActivity, zArr3, (byte) 16);
                        break;
                    }
                }
                break;
            case 22:
                f19 f19Var = ((s09) obj).h;
                z85 z85Var = f19Var.d;
                ArrayList arrayList4 = f19Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    f19Var.w = true;
                    f19Var.h.a(i2, true);
                    int i7 = ((q09) arrayList4.get(i2)).d;
                    int K0 = z85Var.K0();
                    if ((z85Var.m(i7) != null || Math.abs(i7 - K0) <= f19Var.r * 9) && yda.c()) {
                        l09 l09Var = new l09(f19Var.getContext());
                        l09Var.a = ((q09) arrayList4.get(i2)).d;
                        z85Var.v0(l09Var);
                        break;
                    } else {
                        f19Var.c.I0();
                        ox6 ox6Var = f19Var.f;
                        ox6Var.b = K0 < i7 ? 0 : 1;
                        ox6Var.g(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                ik ikVar = (ik) obj;
                EditTextBoldCursor editTextBoldCursor = ikVar.l1;
                pm.x1(editTextBoldCursor);
                ikVar.m1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                ikVar.dismiss();
                break;
            case 24:
                ((ch9) obj).T.h4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                lpa lpaVar = ((mpa) obj).d2;
                int i9 = lpa.w;
                lpaVar.a(i2);
                break;
            case 27:
                ((lpa) obj).a(i2);
                break;
            default:
                tza tzaVar = (tza) obj;
                tzaVar.l0.E(i2);
                tzaVar.x0(i2, true);
                break;
        }
    }

    public /* synthetic */ v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
