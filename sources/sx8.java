// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sx8 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public sx8(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, nd] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // d6
    public final void b(int i) {
        long j;
        int i2;
        ?? r6;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        zna znaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                wx8 wx8Var = profileActivity.O;
                if (wx8Var == null || (znaVar = wx8Var.L0) == null || !znaVar.o0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.F3();
                    return;
                }
            }
            if (i == 2) {
                profileActivity.R2(false);
                return;
            }
            final byte b = 1;
            if (i == 1) {
                TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", X1.id);
                bundle.putBoolean("addContact", true);
                yv2 yv2Var = new yv2(bundle, profileActivity.A0);
                yv2Var.P = new mw8(profileActivity, X1);
                profileActivity.presentFragment(yv2Var);
                return;
            }
            if (i == 3) {
                Bundle j2 = tg4.j(3, "onlySelect", "dialogsType", true);
                j2.putString("selectAlertString", ag6.M0(2131745302, null));
                j2.putString("selectAlertStringGroup", ag6.M0(2131745303, null));
                rl3 rl3Var = new rl3(j2);
                rl3Var.E2 = profileActivity;
                profileActivity.presentFragment(rl3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.e1);
                profileActivity.presentFragment(new yv2(bundle2, profileActivity.A0));
                return;
            }
            if (i == 5) {
                TLRPC.User X12 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X12 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                String M0 = ag6.M0(2131751509, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131754088, null);
                alertDialog$Builder.j(ag6.M0(2131751555, null), new ue8((Object) this, (Object) X12, (byte) 13));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                profileActivity.showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, profileActivity.A0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.L2(false);
                return;
            }
            if (i == 45) {
                profileActivity.L2(true);
                return;
            }
            byte b2 = 17;
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new mr8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                hvb hvbVar = profileActivity.A0;
                vj8 vj8Var = new vj8(this, b2);
                Pattern pattern = rj.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    ly0 h = io9.h(1, null, context, false);
                    yx0 yx0Var = h.w0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    x89 x89Var = new x89(context);
                    linearLayout.addView(x89Var, j0f.t(rt7.u1, rt7.u1, 17, 0, 21, 0, 11));
                    x89Var.f(R.raw.raised_hand, rt7.u1, rt7.u1, null);
                    x89Var.setAutoRepeat(false);
                    x89Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(pl.o());
                    textView2.setGravity(17);
                    textView2.setText(ag6.M0(2131751379, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = lvb.G6;
                    jwb.X(textView2, i12, hvbVar);
                    linearLayout.addView(textView2, j0f.t(-1, -2, 17, 20, 0, 20, 14));
                    nr8 nr8Var = new nr8(context, hvbVar);
                    nr8Var.a.l(ag6.M0(2131751378, null), false);
                    nr8Var.b.setText(ag6.M0(2131751375, null));
                    nr8Var.d.setVisibility(8);
                    ImageView imageView = nr8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    jwb.s(imageView, i12, hvbVar, mode);
                    linearLayout.addView(nr8Var, j0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    nr8 nr8Var2 = new nr8(context, hvbVar);
                    nr8Var2.a.l(ag6.M0(2131751377, null), false);
                    nr8Var2.b.setText(ag6.M0(2131751374, null));
                    nr8Var2.d.setVisibility(8);
                    ImageView imageView2 = nr8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    jwb.s(imageView2, i12, hvbVar, mode);
                    linearLayout.addView(nr8Var2, j0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    nr8 nr8Var3 = new nr8(context, hvbVar);
                    nr8Var3.a.l(ag6.M0(2131751376, null), false);
                    nr8Var3.b.setText(ag6.M0(2131751373, null));
                    nr8Var3.d.setVisibility(8);
                    ImageView imageView3 = nr8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    jwb.s(imageView3, i12, hvbVar, mode);
                    linearLayout.addView(nr8Var3, j0f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    b61 b61Var = new b61(hvbVar, context, true);
                    b61Var.setOnClickListener(new t(zArr, yx0Var, (byte) 16));
                    b61Var.f();
                    b61Var.i(ag6.M0(2131751380, null), false, true);
                    linearLayout.addView(b61Var, j0f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.N = linearLayout;
                    h.show();
                    h.n(new lg2(zArr, vj8Var, (byte) 23));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().s5(profileActivity.e1, 0, false, new fq2(profileActivity, r9, b));
                return;
            }
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = ag6.J0(1, "DeleteTopics");
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic f = kh7.s1(i10).j4.f(profileActivity.f1, profileActivity.g1);
                final byte b3 = 0;
                qdVar2.U = ag6.a0("DeleteSelectedTopic", null, 2131751455, f == null ? "topic" : f.title);
                alertDialog$Builder2.j(ag6.M0(2131751555, null), new nd(this) { // from class: qx8
                    public final /* synthetic */ sx8 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // nd
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void n(qd qdVar3, int i13) {
                        zo5 zo5Var;
                        zo5 zo5Var2;
                        zo5 zo5Var3;
                        zo5 zo5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        tg7 tg7Var;
                        TLRPC.Photo photo;
                        byte b4 = b3;
                        sx8 sx8Var = this.b;
                        switch (b4) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = sx8Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                profileActivity2.getMessagesController().j4.d(arrayList, profileActivity2.f1);
                                profileActivity2.J1 = (byte) 0;
                                zo5Var = ((e) profileActivity2).parentLayout;
                                if (zo5Var != null) {
                                    zo5Var2 = ((e) profileActivity2).parentLayout;
                                    if (zo5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < zo5Var3.getFragmentStack().size(); i16++) {
                                            zo5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) zo5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof bw1) && ((bw1) eVar).c() == profileActivity2.g1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new c41(n21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, ag6.J0(1, "TopicsDeleted")).j();
                                }
                                qdVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = sx8Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (kh7.s1(i14).x2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    i5.b(i15);
                                    break;
                                } else {
                                    profileActivity3.j1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = sx8Var.b;
                                int realPosition = profileActivity4.o0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                TLRPC.UserFull userFull = profileActivity4.w2;
                                if (profileActivity4.J2 == null || realPosition != 0) {
                                    if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                        userFull.fallback_photo = null;
                                        userFull.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().m2(userFull, true);
                                        profileActivity4.e4(false);
                                    }
                                    if (profileActivity4.o0.getRealCount() == 1) {
                                        profileActivity4.t3(true);
                                    }
                                    if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize x = ze4.x(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize x2 = ze4.x(F2.sizes, 1000, false, null, false);
                                            if (x != null && x2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                        }
                                        profileActivity4.getMessagesController().j0(null);
                                    } else {
                                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                        tL_inputPhoto.id = F.id;
                                        tL_inputPhoto.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        tL_inputPhoto.file_reference = bArr;
                                        if (bArr == null) {
                                            tL_inputPhoto.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                        ak7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new ri7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                    }
                                    zw8 zw8Var = profileActivity4.o0;
                                    ArrayList arrayList2 = zw8Var.Y0;
                                    ArrayList arrayList3 = zw8Var.W0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (tg7Var = zw8Var.T0) == null) {
                                            arrayList3.remove(realPosition);
                                            zw8Var.V0.remove(realPosition);
                                            zw8Var.U0.remove(realPosition);
                                            zw8Var.X0.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            zw8Var.Z0.remove(realPosition);
                                            zw8Var.a1.remove(realPosition);
                                            zw8Var.b1.remove(realPosition);
                                            zw8Var.e1.delete(realPosition);
                                            zw8Var.c1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                zw8Var.Q0 = (lr5) arrayList2.get(0);
                                                zw8Var.R0 = null;
                                                zw8Var.S0 = null;
                                            }
                                            zw8Var.E0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            tg7Var.e(photo2.id);
                                            z = true;
                                        }
                                    }
                                    if (z || profileActivity4.o0.getRealCount() <= 0) {
                                        profileActivity4.o0.setVisibility(8);
                                        profileActivity4.f0.setForegroundAlpha(1.0f);
                                        profileActivity4.Y.setVisibility(0);
                                        profileActivity4.I0 = true;
                                        View m = profileActivity4.c.m(0);
                                        if (m != null) {
                                            profileActivity4.a.A0(0, m.getTop() - profileActivity4.d2(), j63.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.r0.a();
                                    if (profileActivity4.p6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                    }
                                    profileActivity4.p2 = (pl.Q1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || pl.C1()) ? false : true;
                                    profileActivity4.J2 = null;
                                    profileActivity4.K2 = null;
                                    zw8 zw8Var2 = profileActivity4.o0;
                                    zw8Var2.I0 = true;
                                    zw8Var2.L0 = profileActivity4.L2;
                                    zw8Var2.r1 = null;
                                    zw8Var2.s1 = null;
                                    zw8Var2.setCreateThumbFromParent(false);
                                    profileActivity4.e4(true);
                                    profileActivity4.C3(false, true);
                                    rt7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = kh7.u5;
                                    notificationCenter.k(2, Integer.valueOf(kh7.u5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(ag6.M0(2131752562, null), new ab8((byte) 10));
                qdVar2.show();
                TextView textView3 = (TextView) qdVar2.c(-1);
                if (textView3 != null) {
                    jwb.X(textView3, lvb.q7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                di9.A0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.q1) {
                    profileActivity.presentFragment(k5c.f0(profileActivity.f1, profileActivity.g1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j3 = profileActivity.f1;
                if (j3 != 0) {
                    bundle3.putLong("chat_id", j3);
                } else if (profileActivity.s2) {
                    bundle3.putLong("user_id", profileActivity.e1);
                }
                ua2 ua2Var = new ua2(bundle3);
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    ua2Var.q0(chatFull);
                } else {
                    ua2Var.r0(profileActivity.w2);
                }
                profileActivity.presentFragment(ua2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                TLRPC.User X13 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
                if (X13 != null) {
                    Bundle j4 = tg4.j(2, "onlySelect", "dialogsType", true);
                    j4.putBoolean("resetDelegate", false);
                    j4.putBoolean("closeFragment", false);
                    rl3 rl3Var2 = new rl3(j4);
                    rl3Var2.E2 = new wa8((Object) this, (Object) X13, (Object) rl3Var2, (byte) 3);
                    profileActivity.presentFragment(rl3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.W2();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.E2 != null) {
                        j = uh3.E(r0.id);
                    } else {
                        j = profileActivity.e1;
                        if (j == 0) {
                            long j5 = profileActivity.f1;
                            if (j5 == 0) {
                                return;
                            } else {
                                j = -j5;
                            }
                        }
                    }
                    sw6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = sw6.U1;
                    mediaDataController.z0(j, 0, null);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            }
            if (i == 15) {
                i2 = 16;
            } else {
                if (i != 16) {
                    if (i == 17) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("chat_id", profileActivity.f1);
                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle4.putBoolean("open_search", true);
                        rh2 rh2Var = new rh2(bundle4);
                        rh2Var.B0(profileActivity.v2);
                        profileActivity.presentFragment(rh2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.Z2();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(c9b.e0(profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.c3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.T2();
                        return;
                    }
                    if (i == 48) {
                        x1d x1dVar = new x1d(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)));
                        x1dVar.g0 = true;
                        profileActivity.presentFragment(x1dVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle j6 = wx6.j(2, TeXSymbolParser.TYPE_ATTR);
                        j6.putLong("dialog_id", -profileActivity.f1);
                        pq6 pq6Var = new pq6(j6, null);
                        pq6Var.c = profileActivity.v2;
                        profileActivity.presentFragment(pq6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        String M02 = ag6.M0(2131754063, null);
                        qd qdVar3 = alertDialog$Builder3.a;
                        qdVar3.S = M02;
                        qdVar3.U = ag6.M0(2131754064, null);
                        alertDialog$Builder3.j(ag6.M0(2131744513, null), new nd(this) { // from class: qx8
                            public final /* synthetic */ sx8 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // nd
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void n(qd qdVar32, int i13) {
                                zo5 zo5Var;
                                zo5 zo5Var2;
                                zo5 zo5Var3;
                                zo5 zo5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                tg7 tg7Var;
                                TLRPC.Photo photo;
                                byte b4 = b;
                                sx8 sx8Var = this.b;
                                switch (b4) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = sx8Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                        profileActivity2.getMessagesController().j4.d(arrayList, profileActivity2.f1);
                                        profileActivity2.J1 = (byte) 0;
                                        zo5Var = ((e) profileActivity2).parentLayout;
                                        if (zo5Var != null) {
                                            zo5Var2 = ((e) profileActivity2).parentLayout;
                                            if (zo5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < zo5Var3.getFragmentStack().size(); i16++) {
                                                    zo5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) zo5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof bw1) && ((bw1) eVar).c() == profileActivity2.g1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new c41(n21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, ag6.J0(1, "TopicsDeleted")).j();
                                        }
                                        qdVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = sx8Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (kh7.s1(i14).x2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            i5.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.j1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = sx8Var.b;
                                        int realPosition = profileActivity4.o0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.o0.F(realPosition);
                                        TLRPC.UserFull userFull = profileActivity4.w2;
                                        if (profileActivity4.J2 == null || realPosition != 0) {
                                            if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                userFull.fallback_photo = null;
                                                userFull.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().m2(userFull, true);
                                                profileActivity4.e4(false);
                                            }
                                            if (profileActivity4.o0.getRealCount() == 1) {
                                                profileActivity4.t3(true);
                                            }
                                            if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize x = ze4.x(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize x2 = ze4.x(F2.sizes, 1000, false, null, false);
                                                    if (x != null && x2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                                    }
                                                } else {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                }
                                                profileActivity4.getMessagesController().j0(null);
                                            } else {
                                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                tL_inputPhoto.id = F.id;
                                                tL_inputPhoto.access_hash = F.access_hash;
                                                byte[] bArr = F.file_reference;
                                                tL_inputPhoto.file_reference = bArr;
                                                if (bArr == null) {
                                                    tL_inputPhoto.file_reference = new byte[0];
                                                }
                                                profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                                ak7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new ri7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                            }
                                            zw8 zw8Var = profileActivity4.o0;
                                            ArrayList arrayList2 = zw8Var.Y0;
                                            ArrayList arrayList3 = zw8Var.W0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (tg7Var = zw8Var.T0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    zw8Var.V0.remove(realPosition);
                                                    zw8Var.U0.remove(realPosition);
                                                    zw8Var.X0.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    zw8Var.Z0.remove(realPosition);
                                                    zw8Var.a1.remove(realPosition);
                                                    zw8Var.b1.remove(realPosition);
                                                    zw8Var.e1.delete(realPosition);
                                                    zw8Var.c1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        zw8Var.Q0 = (lr5) arrayList2.get(0);
                                                        zw8Var.R0 = null;
                                                        zw8Var.S0 = null;
                                                    }
                                                    zw8Var.E0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    tg7Var.e(photo2.id);
                                                    z = true;
                                                }
                                            }
                                            if (z || profileActivity4.o0.getRealCount() <= 0) {
                                                profileActivity4.o0.setVisibility(8);
                                                profileActivity4.f0.setForegroundAlpha(1.0f);
                                                profileActivity4.Y.setVisibility(0);
                                                profileActivity4.I0 = true;
                                                View m = profileActivity4.c.m(0);
                                                if (m != null) {
                                                    profileActivity4.a.A0(0, m.getTop() - profileActivity4.d2(), j63.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.r0.a();
                                            if (profileActivity4.p6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                            }
                                            profileActivity4.p2 = (pl.Q1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || pl.C1()) ? false : true;
                                            profileActivity4.J2 = null;
                                            profileActivity4.K2 = null;
                                            zw8 zw8Var2 = profileActivity4.o0;
                                            zw8Var2.I0 = true;
                                            zw8Var2.L0 = profileActivity4.L2;
                                            zw8Var2.r1 = null;
                                            zw8Var2.s1 = null;
                                            zw8Var2.setCreateThumbFromParent(false);
                                            profileActivity4.e4(true);
                                            profileActivity4.C3(false, true);
                                            rt7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = kh7.u5;
                                            notificationCenter.k(2, Integer.valueOf(kh7.u5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(ag6.M0(2131752562, null), null);
                        profileActivity.showDialog(qdVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        vu0.l(i9, profileActivity.e1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || e21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            zw8 zw8Var = profileActivity.o0;
                            lr5 D = zw8Var.D(zw8Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                ze4.H(i8);
                                File L = ze4.L(D.f, z ? "mp4" : null, true, true);
                                if (z && !L.exists()) {
                                    L = new File(ze4.A(0), ze4.s("mp4", D.f));
                                }
                                if (L.exists()) {
                                    MediaController.g0(L.toString(), profileActivity.getParentActivity(), 0, null, null, new sa((byte) 5, this, z));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i == 30) {
                        profileActivity.presentFragment(new UserInfoActivity());
                        return;
                    }
                    if (i == 40) {
                        pa8 pa8Var = new pa8();
                        pa8Var.I = profileActivity;
                        profileActivity.presentFragment(pa8Var);
                        return;
                    }
                    if (i == 42) {
                        if (pl.g(profileActivity.getMessagesController().P2 + "/" + bjc.p(profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1))))) {
                            c41.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new wf1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new gm6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (kh7.s1(i3).x2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                i5.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.o0.getRealPosition();
                            lr5 D2 = profileActivity.o0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                ze4.H(i4);
                                Drawable[] drawableArr = PhotoViewer.e9;
                                File L2 = ze4.L(D2.f, PhotoViewer.o0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    lr5 G = profileActivity.o0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    ze4.H(i5);
                                    str = ze4.L(G == null ? null : G.f, PhotoViewer.o0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.r0.p(L2.getAbsolutePath(), str, r9);
                                return;
                            }
                            return;
                        }
                        if (i != 35) {
                            if (i == 36) {
                                profileActivity.Y2();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                        zw8 zw8Var2 = profileActivity.o0;
                        lr5 D3 = zw8Var2.D(zw8Var2.getRealPosition());
                        if (D3 != null) {
                            byte b4 = D3.p;
                            qd qdVar4 = alertDialog$Builder4.a;
                            if (b4 == 2) {
                                r6 = 0;
                                qdVar4.S = ag6.M0(2131754068, null);
                                qdVar4.U = ag6.M0(2131754070, null);
                            } else {
                                r6 = 0;
                                qdVar4.S = ag6.M0(2131754079, null);
                                qdVar4.U = ag6.M0(2131754081, null);
                            }
                            final byte b5 = 2;
                            alertDialog$Builder4.j(ag6.M0(2131751555, r6), new nd(this) { // from class: qx8
                                public final /* synthetic */ sx8 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // nd
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void n(qd qdVar32, int i13) {
                                    zo5 zo5Var;
                                    zo5 zo5Var2;
                                    zo5 zo5Var3;
                                    zo5 zo5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    tg7 tg7Var;
                                    TLRPC.Photo photo;
                                    byte b42 = b5;
                                    sx8 sx8Var = this.b;
                                    switch (b42) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = sx8Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.g1));
                                            profileActivity2.getMessagesController().j4.d(arrayList, profileActivity2.f1);
                                            profileActivity2.J1 = (byte) 0;
                                            zo5Var = ((e) profileActivity2).parentLayout;
                                            if (zo5Var != null) {
                                                zo5Var2 = ((e) profileActivity2).parentLayout;
                                                if (zo5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < zo5Var3.getFragmentStack().size(); i16++) {
                                                        zo5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) zo5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof bw1) && ((bw1) eVar).c() == profileActivity2.g1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new c41(n21.a(parentActivity2), profileActivity2.A0).Q(R.raw.ic_delete, 36, ag6.J0(1, "TopicsDeleted")).j();
                                            }
                                            qdVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = sx8Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (kh7.s1(i14).x2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                i5.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.j1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = sx8Var.b;
                                            int realPosition2 = profileActivity4.o0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.o0.F(realPosition2);
                                            TLRPC.UserFull userFull = profileActivity4.w2;
                                            if (profileActivity4.J2 == null || realPosition2 != 0) {
                                                if (profileActivity4.v5 && F != null && userFull != null && (photo = userFull.fallback_photo) != null && photo.id == F.id) {
                                                    userFull.fallback_photo = null;
                                                    userFull.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().m2(userFull, true);
                                                    profileActivity4.e4(false);
                                                }
                                                if (profileActivity4.o0.getRealCount() == 1) {
                                                    profileActivity4.t3(true);
                                                }
                                                if (F == null || profileActivity4.o0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.o0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize x = ze4.x(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize x2 = ze4.x(F2.sizes, 1000, false, null, false);
                                                        if (x != null && x2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = x.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = x2.location;
                                                        }
                                                    } else {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                    }
                                                    profileActivity4.getMessagesController().j0(null);
                                                } else {
                                                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                                    tL_inputPhoto.id = F.id;
                                                    tL_inputPhoto.access_hash = F.access_hash;
                                                    byte[] bArr = F.file_reference;
                                                    tL_inputPhoto.file_reference = bArr;
                                                    if (bArr == null) {
                                                        tL_inputPhoto.file_reference = new byte[0];
                                                    }
                                                    profileActivity4.getMessagesController().j0(tL_inputPhoto);
                                                    ak7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new ri7(messagesStorage, profileActivity4.e1, F.id, (byte) 0));
                                                }
                                                zw8 zw8Var3 = profileActivity4.o0;
                                                ArrayList arrayList2 = zw8Var3.Y0;
                                                ArrayList arrayList3 = zw8Var3.W0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (tg7Var = zw8Var3.T0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        zw8Var3.V0.remove(realPosition2);
                                                        zw8Var3.U0.remove(realPosition2);
                                                        zw8Var3.X0.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        zw8Var3.Z0.remove(realPosition2);
                                                        zw8Var3.a1.remove(realPosition2);
                                                        zw8Var3.b1.remove(realPosition2);
                                                        zw8Var3.e1.delete(realPosition2);
                                                        zw8Var3.c1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            zw8Var3.Q0 = (lr5) arrayList2.get(0);
                                                            zw8Var3.R0 = null;
                                                            zw8Var3.S0 = null;
                                                        }
                                                        zw8Var3.E0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        tg7Var.e(photo2.id);
                                                        z2 = true;
                                                    }
                                                }
                                                if (z2 || profileActivity4.o0.getRealCount() <= 0) {
                                                    profileActivity4.o0.setVisibility(8);
                                                    profileActivity4.f0.setForegroundAlpha(1.0f);
                                                    profileActivity4.Y.setVisibility(0);
                                                    profileActivity4.I0 = true;
                                                    View m = profileActivity4.c.m(0);
                                                    if (m != null) {
                                                        profileActivity4.a.A0(0, m.getTop() - profileActivity4.d2(), j63.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.r0.a();
                                                if (profileActivity4.p6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.p6, true);
                                                }
                                                profileActivity4.p2 = (pl.Q1() || profileActivity4.o2 || !profileActivity4.f0.getImageReceiver().E() || pl.C1()) ? false : true;
                                                profileActivity4.J2 = null;
                                                profileActivity4.K2 = null;
                                                zw8 zw8Var22 = profileActivity4.o0;
                                                zw8Var22.I0 = true;
                                                zw8Var22.L0 = profileActivity4.L2;
                                                zw8Var22.r1 = null;
                                                zw8Var22.s1 = null;
                                                zw8Var22.setCreateThumbFromParent(false);
                                                profileActivity4.e4(true);
                                                profileActivity4.C3(false, true);
                                                rt7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = kh7.u5;
                                                notificationCenter.k(2, Integer.valueOf(kh7.u5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(ag6.M0(2131752562, r6), r6);
                            profileActivity.showDialog(qdVar4);
                            TextView textView4 = (TextView) qdVar4.c(-1);
                            if (textView4 != null) {
                                jwb.X(textView4, lvb.q7, profileActivity.A0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.o0.getRealPosition();
                    TLRPC.Photo F = profileActivity.o0.F(realPosition2);
                    if (F != null) {
                        zw8 zw8Var3 = profileActivity.o0;
                        ArrayList arrayList = zw8Var3.c1;
                        ArrayList arrayList2 = zw8Var3.b1;
                        ArrayList arrayList3 = zw8Var3.a1;
                        ArrayList arrayList4 = zw8Var3.Z0;
                        ArrayList arrayList5 = zw8Var3.X0;
                        ArrayList arrayList6 = zw8Var3.V0;
                        ArrayList arrayList7 = zw8Var3.Y0;
                        ArrayList arrayList8 = zw8Var3.W0;
                        tg7 tg7Var = zw8Var3.T0;
                        if (tg7Var != null) {
                            tg7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            zw8Var3.d1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = zw8Var3.U0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            lr5 lr5Var = (lr5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, lr5Var);
                            lr5 lr5Var2 = (lr5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, lr5Var2);
                            lr5 lr5Var3 = (lr5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, lr5Var3);
                            ykc ykcVar = (ykc) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, ykcVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f2 = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f2);
                            zw8Var3.Q0 = (lr5) arrayList7.get(0);
                        }
                        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
                        TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                        tL_photos_updateProfilePhoto.id = tL_inputPhoto;
                        tL_inputPhoto.id = F.id;
                        tL_inputPhoto.access_hash = F.access_hash;
                        tL_inputPhoto.file_reference = F.file_reference;
                        nic userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new du8(this, userConfig, F, (byte) 5));
                        profileActivity.M.m(profileActivity.e1, F.video_sizes.isEmpty() ? null : 1, 22);
                        TLRPC.User X14 = profileActivity.getMessagesController().X1(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize x = ze4.x(F.sizes, 800, false, null, false);
                        if (X14 != null) {
                            TLRPC.PhotoSize x2 = ze4.x(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = X14.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = x2.location;
                            userProfilePhoto.photo_big = x.location;
                            userConfig.v(X14);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            rt7.f(i7).k(rt7.l0, new Object[0]);
                            profileActivity.e4(true);
                        }
                        zw8 zw8Var4 = profileActivity.o0;
                        zw8Var4.E0.g();
                        zw8Var4.L();
                        return;
                    }
                    return;
                }
                i2 = 16;
            }
            profileActivity.S2(i == i2);
        }
    }
}
