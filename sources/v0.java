// default package

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(int i, hh7 hh7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = hh7Var;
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
                ((ege) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((l) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((zk2) view).c(z, true);
                break;
            case 3:
                ((qx1) obj).w8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                s42 s42Var = ((ChatAttachAlertPhotoLayout) obj).d;
                s42Var.j2.getActionBarMenuOnItemClick().b(i2);
                s42Var.k2.x(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                aa4 aa4Var = (aa4) obj;
                if (aa4Var.n != null && i2 != aa4Var.s) {
                    zae zaeVar = aa4Var.r;
                    if (zaeVar != null) {
                        zaeVar.A = i2;
                    }
                    aa4Var.b(i2, true);
                    aa4Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((ah4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ei4 ei4Var = (ei4) obj;
                ci4 ci4Var = ei4Var.O;
                if (ci4Var != null && i2 < ci4Var.l.size()) {
                    ((yh4) ei4Var.O.l.get(i2)).getClass();
                    ((yh4) ei4Var.O.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((kk5) obj).k1.x(i2, true);
                break;
            case 10:
                kk5 kk5Var = (kk5) ((in5) obj).d;
                kk5Var.A0(i2);
                kk5Var.dismiss();
                break;
            case 11:
                jw6 jw6Var = (jw6) obj;
                if (!jw6Var.c.r() && !jw6Var.c.L) {
                    int v0 = jw6Var.v0(i2);
                    if (jw6Var.c.getCurrentPosition() == v0) {
                        Object k0 = jw6Var.k0();
                        if (k0 instanceof iw6) {
                            ((iw6) k0).x();
                            break;
                        }
                    } else {
                        jw6Var.C0(v0, true);
                        jw6Var.c.E(v0);
                        break;
                    }
                }
                break;
            case 12:
                ((jz6) obj).V.l1(i2 + 8);
                break;
            case 13:
                itb itbVar = (itb) obj;
                boolean contains = itbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = itbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    itbVar.e.remove(Integer.valueOf(i2));
                }
                an.e0(itbVar.b, new sh7(itbVar, (byte) 3));
                break;
            case 14:
                ((k08) obj).E1(i2);
                break;
            case 15:
                la8 la8Var = (la8) obj;
                if (la8Var.e.getAdapter() instanceof c84) {
                    i94 i94Var = ((c84) la8Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !i94Var.A1) {
                        if (i2 == 0 && i94Var.z1) {
                            i94Var.N(true, true, false);
                            break;
                        }
                    } else {
                        i94Var.N(true, false, i2 == 1);
                        break;
                    }
                }
                la8Var.e.x(i2, false);
                break;
            case 16:
                nn8 nn8Var = (nn8) obj;
                o8 o8Var = nn8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    nn8Var.O.d(true);
                }
                if (i2 == 0) {
                    dl.J(nn8Var.getParentActivity(), nn8Var.L.a(), new jn8(nn8Var, (byte) 4));
                    break;
                } else {
                    nn8Var.i0(nn8Var.b, nn8Var.c, true, 0);
                    nn8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                bp8 bp8Var = (bp8) obj;
                o8 o8Var2 = bp8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    bp8Var.q0.d(true);
                }
                if (i2 == 0) {
                    dl.J(bp8Var.getParentActivity(), bp8Var.Y.a(), new to8(bp8Var, b2));
                    break;
                } else {
                    bp8Var.r0(0, true);
                    break;
                }
                break;
            case 18:
                hh7 hh7Var = (hh7) obj;
                int i3 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    an.h3(new kk7((Object) xoa.B(i2), hh7.E0(hh7Var.k), hh7Var.i1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((z39) obj).b.x(i2, true);
                break;
            case 20:
                dpe dpeVar = (dpe) obj;
                if (dpeVar.b0 == null && view.getAlpha() != 0.0f) {
                    dpeVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i2 == 0) {
                    b69 b69Var = profileActivity.R;
                    if (!b69Var.r1) {
                        if (t0b.z0(b69Var.getClosestTab())) {
                            b69 b69Var2 = profileActivity.R;
                            profileActivity.R.a1(b69Var2.y1(b69Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().r5()) {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            nub D = nub.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new m79(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new w09((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (t0b.z0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    b69 b69Var3 = profileActivity.R;
                    int y1 = b69Var3.y1(b69Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(y1, a);
                    f91 f91Var = profileActivity.M5;
                    if (f91Var != null) {
                        f91Var.run();
                        profileActivity.M5 = null;
                    }
                    p51.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<hh7> actionModeSelected = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.R.E(false);
                    if (!arrayList2.isEmpty()) {
                        kk7 kk7Var = new kk7((Object) profileActivity, a, y1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(y1, a, arrayList2);
                        w51.b0(profileActivity).K(R.raw.chats_archived, an.X2(oo6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), oo6.M0(2131743334, null), kk7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    f91 f91Var2 = profileActivity.M5;
                    if (f91Var2 != null) {
                        f91Var2.run();
                        profileActivity.M5 = null;
                    }
                    p51.e();
                    boolean z3 = profileActivity.R.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<hh7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        i = 0;
                        for (int i5 = 0; i5 < actionModeSelected2.size(); i5++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i5).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    profileActivity.R.E(false);
                    if (z3) {
                        profileActivity.R.l1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i6);
                            zArr2[i6] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().S1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.M5 = new f91((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        fn7 fn7Var = new fn7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? w51.b0(profileActivity).L(R.raw.contact_check, oo6.G(i, "StorySavedTitle", new Object[0]), oo6.M0(2131743934, null), oo6.M0(2131743334, null), fn7Var).j() : w51.b0(profileActivity).J(R.raw.chats_archived, oo6.G(i, "StoryArchived", new Object[0]), oo6.M0(2131743334, null), 5000, false, fn7Var).j()).w = new s39(profileActivity, zArr3, (byte) 12);
                        break;
                    }
                }
                break;
            case 22:
                gg9 gg9Var = ((rf9) obj).h;
                ph5 ph5Var = gg9Var.d;
                ArrayList arrayList4 = gg9Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    gg9Var.w = true;
                    gg9Var.h.a(i2, true);
                    int i7 = ((pf9) arrayList4.get(i2)).d;
                    int K0 = ph5Var.K0();
                    if ((ph5Var.m(i7) != null || Math.abs(i7 - K0) <= gg9Var.r * 9) && pwa.c()) {
                        jf9 jf9Var = new jf9(gg9Var.getContext());
                        jf9Var.a = ((pf9) arrayList4.get(i2)).d;
                        ph5Var.v0(jf9Var);
                        break;
                    } else {
                        gg9Var.c.I0();
                        v87 v87Var = gg9Var.f;
                        v87Var.b = K0 < i7 ? 0 : 1;
                        v87Var.d(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                rk rkVar = (rk) obj;
                EditTextBoldCursor editTextBoldCursor = rkVar.l1;
                an.x1(editTextBoldCursor);
                rkVar.m1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                rkVar.dismiss();
                break;
            case 24:
                ((fx9) obj).T.h4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                i9b i9bVar = ((j9b) obj).d2;
                int i9 = i9b.w;
                i9bVar.a(i2);
                break;
            case 27:
                ((i9b) obj).a(i2);
                break;
            default:
                fkb fkbVar = (fkb) obj;
                fkbVar.l0.E(i2);
                fkbVar.x0(i2, true);
                break;
        }
    }

    public /* synthetic */ v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
