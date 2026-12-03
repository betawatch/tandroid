// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class py9 extends la {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public py9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // sc9
    public final int b() {
        return this.d.s.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((qy9) this.d.s.get(i)).a;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        String str;
        View view = pd9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((qy9) arrayList.get(i)).a == 1) {
            ((qqb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((qy9) arrayList.get(i)).a == 6) {
            uqb uqbVar = (uqb) view;
            ty9 c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                uqbVar.f(pf6.M0(2131745635, null), c0.a, true);
                int i2 = xtb.ck;
                uqbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.b0(uqbVar, i2);
                return;
            }
            uqbVar.f(pf6.M0(2131745628, null), c0.b, false);
            int i3 = xtb.Zj;
            uqbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.b0(uqbVar, i3);
            return;
        }
        if (((qy9) arrayList.get(i)).a == 7) {
            grb grbVar = (grb) view;
            if (i != saveToGallerySettingsActivity.h) {
                grbVar.setText(((qy9) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.c0().c;
            if (saveToGallerySettingsActivity.c != null) {
                grbVar.setText(pf6.a0("SaveToGalleryVideoHintCurrent", null, 2131745631, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                grbVar.setText(pf6.a0("SaveToGalleryVideoHintUser", null, 2131745629, new Object[0]));
                return;
            } else if (i4 == 4) {
                grbVar.setText(pf6.a0("SaveToGalleryVideoHintChannels", null, 2131745632, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    grbVar.setText(pf6.a0("SaveToGalleryVideoHintGroup", null, 2131745630, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((qy9) arrayList.get(i)).a == 5) {
            ((gj5) view).setText(((qy9) arrayList.get(i)).d);
            return;
        }
        if (((qy9) arrayList.get(i)).a == 2) {
            vgc vgcVar = (vgc) view;
            sy9 sy9Var = ((qy9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(sy9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? pf6.M0(2131745616, null) : ix2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            vgcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (sy9Var.a()) {
                if (sy9Var.a) {
                    sb.append(pf6.M0(2131745635, null));
                }
                if (sy9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = sy9Var.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(pf6.a0("SaveToGalleryVideos", null, 2131745628, new Object[0]));
                    } else {
                        sb.append(pf6.a0("SaveToGalleryVideosUpTo", null, 2131745627, ol.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(pf6.M0(2131745636, null));
            }
            vgcVar.d(b2, str, sb, i == arrayList.size() - 1 || ((qy9) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                qqb qqbVar = new qqb(viewGroup.getContext());
                qqbVar.o(R.drawable.msg_contact_add, pf6.M0(2131747637, null), true);
                qqbVar.g(xtb.v6, xtb.u6);
                vub.h(xtb.d6, null, qqbVar);
                view3 = qqbVar;
                break;
            case 2:
                View vgcVar = new vgc(4, 0, null, viewGroup.getContext(), false, false);
                vub.h(xtb.d6, null, vgcVar);
                view = vgcVar;
                view3 = view;
                break;
            case 3:
                view2 = new fia(viewGroup.getContext(), (dn9) null);
                view3 = view2;
                break;
            case 4:
                qqb qqbVar2 = new qqb(viewGroup.getContext());
                qqbVar2.k(pf6.M0(2131747629, null), false);
                qqbVar2.g(-1, xtb.p7);
                vub.h(xtb.d6, null, qqbVar2);
                view2 = qqbVar2;
                view3 = view2;
                break;
            case 5:
                View gj5Var = new gj5(viewGroup.getContext());
                vub.h(xtb.d6, null, gj5Var);
                view2 = gj5Var;
                view3 = view2;
                break;
            case 6:
                View uqbVar = new uqb(viewGroup.getContext());
                vub.h(xtb.d6, null, uqbVar);
                view2 = uqbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new grb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                f4a f4aVar = new f4a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                ry9 ry9Var = new ry9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                ry9Var.setTextSize(ol.M(13.0f));
                ry9Var.setText(ol.j0(524288L, true, false));
                frameLayout.addView(ry9Var, tye.e(-2, -2, 83));
                ry9 ry9Var2 = new ry9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                ry9Var2.setTextSize(ol.M(13.0f));
                frameLayout.addView(ry9Var2, tye.e(-2, -2, 81));
                ry9 ry9Var3 = new ry9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                ry9Var3.setTextSize(ol.M(13.0f));
                ry9Var3.setText(ol.j0(4194304000L, true, false));
                frameLayout.addView(ry9Var3, tye.e(-2, -2, 85));
                linearLayout.addView(frameLayout, tye.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(f4aVar, tye.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                f4aVar.setReportChanges(true);
                f4aVar.setDelegate(new rn2(this, f4aVar, ry9Var, ry9Var2, ry9Var3));
                f4aVar.setProgress(((float) j) > 7.340032E7f ? z00.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                f4aVar.y.n(false, f4aVar.getProgress());
                vub.h(xtb.d6, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                ugc ugcVar = new ugc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (uh3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = zg7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = zg7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                ugcVar.a(null, M0);
                vub.h(xtb.d6, saveToGallerySettingsActivity.getResourceProvider(), ugcVar);
                view2 = ugcVar;
                view3 = view2;
                break;
            case 10:
                view2 = new fia(viewGroup.getContext(), (dn9) null);
                view3 = view2;
                break;
        }
        return ny6.h(view3, view3, -1, -2);
    }
}
