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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aaa extends oa {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public aaa(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // un9
    public final int b() {
        return this.d.s.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((baa) this.d.s.get(i)).a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        String str;
        View view = qo9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((baa) arrayList.get(i)).a == 1) {
            ((ymd) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((baa) arrayList.get(i)).a == 6) {
            cnd cndVar = (cnd) view;
            eaa k0 = saveToGallerySettingsActivity.k0();
            if (i == saveToGallerySettingsActivity.e) {
                cndVar.f(oo6.M0(2131745482, null), k0.a, true);
                int i2 = fqd.Uj;
                cndVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.j0(cndVar, i2);
                return;
            }
            cndVar.f(oo6.M0(2131745475, null), k0.b, false);
            int i3 = fqd.Rj;
            cndVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.j0(cndVar, i3);
            return;
        }
        if (((baa) arrayList.get(i)).a == 7) {
            ond ondVar = (ond) view;
            if (i != saveToGallerySettingsActivity.h) {
                ondVar.setText(((baa) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.k0().c;
            if (saveToGallerySettingsActivity.c != null) {
                ondVar.setText(oo6.a0("SaveToGalleryVideoHintCurrent", null, 2131745478, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                ondVar.setText(oo6.a0("SaveToGalleryVideoHintUser", null, 2131745476, new Object[0]));
                return;
            } else if (i4 == 4) {
                ondVar.setText(oo6.a0("SaveToGalleryVideoHintChannels", null, 2131745479, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    ondVar.setText(oo6.a0("SaveToGalleryVideoHintGroup", null, 2131745477, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((baa) arrayList.get(i)).a == 5) {
            ((mr5) view).setText(((baa) arrayList.get(i)).d);
            return;
        }
        if (((baa) arrayList.get(i)).a == 2) {
            xde xdeVar = (xde) view;
            daa daaVar = ((baa) arrayList.get(i)).c;
            TLObject f2 = saveToGallerySettingsActivity.getMessagesController().f2(daaVar.d);
            if (f2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) f2;
                str = user.self ? oo6.M0(2131745463, null) : a03.m(0, user.first_name, user.last_name);
            } else {
                str = f2 instanceof TLRPC.Chat ? ((TLRPC.Chat) f2).title : null;
            }
            xdeVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (daaVar.a()) {
                if (daaVar.a) {
                    sb.append(oo6.M0(2131745482, null));
                }
                if (daaVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = daaVar.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(oo6.a0("SaveToGalleryVideos", null, 2131745475, new Object[0]));
                    } else {
                        sb.append(oo6.a0("SaveToGalleryVideosUpTo", null, 2131745474, an.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(oo6.M0(2131745483, null));
            }
            xdeVar.d(f2, str, sb, i == arrayList.size() - 1 || ((baa) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        int i2;
        TLObject O0;
        int i3;
        View view;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view2 = null;
        switch (i) {
            case 1:
                ymd ymdVar = new ymd(viewGroup.getContext());
                ymdVar.o(R.drawable.msg_contact_add, oo6.M0(2131747488, null), true);
                ymdVar.g(fqd.p6, fqd.o6);
                hrd.h(fqd.X5, null, ymdVar);
                view2 = ymdVar;
                break;
            case 2:
                View xdeVar = new xde(4, 0, null, viewGroup.getContext(), false, false);
                hrd.h(fqd.X5, null, xdeVar);
                view2 = xdeVar;
                break;
            case 3:
                view = new iua(viewGroup.getContext(), (dd9) null);
                view2 = view;
                break;
            case 4:
                ymd ymdVar2 = new ymd(viewGroup.getContext());
                ymdVar2.k(oo6.M0(2131747480, null), false);
                ymdVar2.g(-1, fqd.j7);
                hrd.h(fqd.X5, null, ymdVar2);
                view = ymdVar2;
                view2 = view;
                break;
            case 5:
                View mr5Var = new mr5(viewGroup.getContext());
                hrd.h(fqd.X5, null, mr5Var);
                view = mr5Var;
                view2 = view;
                break;
            case 6:
                View cndVar = new cnd(viewGroup.getContext());
                hrd.h(fqd.X5, null, cndVar);
                view = cndVar;
                view2 = view;
                break;
            case 7:
                view2 = new ond(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                wfa wfaVar = new wfa(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                caa caaVar = new caa(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                caaVar.setTextSize(an.M(13.0f));
                caaVar.setText(an.j0(524288L, true, false));
                frameLayout.addView(caaVar, hyg.e(-2, -2, 83));
                caa caaVar2 = new caa(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                caaVar2.setTextSize(an.M(13.0f));
                frameLayout.addView(caaVar2, hyg.e(-2, -2, 81));
                caa caaVar3 = new caa(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                caaVar3.setTextSize(an.M(13.0f));
                long j = 4194304000L;
                caaVar3.setText(an.j0(4194304000L, true, false));
                frameLayout.addView(caaVar3, hyg.e(-2, -2, 85));
                linearLayout.addView(frameLayout, hyg.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(wfaVar, hyg.t(-1, 38, 0, 5, 0, 5, 4));
                long j2 = saveToGallerySettingsActivity.k0().c;
                if (j2 >= 0 && j2 <= 4194304000L) {
                    j = j2;
                }
                wfaVar.setReportChanges(true);
                wfaVar.setDelegate(new iq2((byte) 14, this, wfaVar, caaVar, caaVar2, caaVar3, false));
                wfaVar.setProgress(((float) j) > 7.340032E7f ? w50.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                wfaVar.y.o(false, wfaVar.getProgress());
                hrd.h(fqd.X5, null, linearLayout);
                view2 = linearLayout;
                break;
            case 9:
                wde wdeVar = new wde(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (cm3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    O0 = wp7.w1(i3).b2(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    O0 = wp7.w1(i2).O0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                wdeVar.a(null, O0);
                hrd.h(fqd.X5, saveToGallerySettingsActivity.getResourceProvider(), wdeVar);
                view = wdeVar;
                view2 = view;
                break;
            case 10:
                view = new iua(viewGroup.getContext(), (dd9) null);
                view2 = view;
                break;
        }
        return cz6.h(view2, view2, -1, -2);
    }
}
