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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ov9 extends ka {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public ov9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // r99
    public final int b() {
        return this.d.s.size();
    }

    @Override // r99
    public final int d(int i) {
        return ((pv9) this.d.s.get(i)).a;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        String str;
        View view = na9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((pv9) arrayList.get(i)).a == 1) {
            ((hnb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((pv9) arrayList.get(i)).a == 6) {
            lnb lnbVar = (lnb) view;
            sv9 a0 = saveToGallerySettingsActivity.a0();
            if (i == saveToGallerySettingsActivity.e) {
                lnbVar.f(sc6.M0(2131745640, null), a0.a, true);
                int i2 = pqb.ck;
                lnbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.Z(lnbVar, i2);
                return;
            }
            lnbVar.f(sc6.M0(2131745633, null), a0.b, false);
            int i3 = pqb.Zj;
            lnbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.Z(lnbVar, i3);
            return;
        }
        if (((pv9) arrayList.get(i)).a == 7) {
            xnb xnbVar = (xnb) view;
            if (i != saveToGallerySettingsActivity.h) {
                xnbVar.setText(((pv9) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.a0().c;
            if (saveToGallerySettingsActivity.c != null) {
                xnbVar.setText(sc6.a0("SaveToGalleryVideoHintCurrent", null, 2131745636, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                xnbVar.setText(sc6.a0("SaveToGalleryVideoHintUser", null, 2131745634, new Object[0]));
                return;
            } else if (i4 == 4) {
                xnbVar.setText(sc6.a0("SaveToGalleryVideoHintChannels", null, 2131745637, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    xnbVar.setText(sc6.a0("SaveToGalleryVideoHintGroup", null, 2131745635, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((pv9) arrayList.get(i)).a == 5) {
            ((kg5) view).setText(((pv9) arrayList.get(i)).d);
            return;
        }
        if (((pv9) arrayList.get(i)).a == 2) {
            mdc mdcVar = (mdc) view;
            rv9 rv9Var = ((pv9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(rv9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? sc6.M0(2131745621, null) : uv2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            mdcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (rv9Var.a()) {
                if (rv9Var.a) {
                    sb.append(sc6.M0(2131745640, null));
                }
                if (rv9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = rv9Var.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(sc6.a0("SaveToGalleryVideos", null, 2131745633, new Object[0]));
                    } else {
                        sb.append(sc6.a0("SaveToGalleryVideosUpTo", null, 2131745632, gl.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(sc6.M0(2131745641, null));
            }
            mdcVar.d(b2, str, sb, i == arrayList.size() - 1 || ((pv9) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                hnb hnbVar = new hnb(viewGroup.getContext());
                hnbVar.o(R.drawable.msg_contact_add, sc6.M0(2131747642, null), true);
                hnbVar.g(pqb.v6, pqb.u6);
                nrb.h(pqb.d6, null, hnbVar);
                view3 = hnbVar;
                break;
            case 2:
                View mdcVar = new mdc(4, 0, null, viewGroup.getContext(), false, false);
                nrb.h(pqb.d6, null, mdcVar);
                view = mdcVar;
                view3 = view;
                break;
            case 3:
                view2 = new efa(viewGroup.getContext(), (ck9) null);
                view3 = view2;
                break;
            case 4:
                hnb hnbVar2 = new hnb(viewGroup.getContext());
                hnbVar2.k(sc6.M0(2131747634, null), false);
                hnbVar2.g(-1, pqb.p7);
                nrb.h(pqb.d6, null, hnbVar2);
                view2 = hnbVar2;
                view3 = view2;
                break;
            case 5:
                View kg5Var = new kg5(viewGroup.getContext());
                nrb.h(pqb.d6, null, kg5Var);
                view2 = kg5Var;
                view3 = view2;
                break;
            case 6:
                View lnbVar = new lnb(viewGroup.getContext());
                nrb.h(pqb.d6, null, lnbVar);
                view2 = lnbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new xnb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                f1a f1aVar = new f1a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                qv9 qv9Var = new qv9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                qv9Var.setTextSize(gl.M(13.0f));
                qv9Var.setText(gl.j0(524288L, true, false));
                frameLayout.addView(qv9Var, que.e(-2, -2, 83));
                qv9 qv9Var2 = new qv9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                qv9Var2.setTextSize(gl.M(13.0f));
                frameLayout.addView(qv9Var2, que.e(-2, -2, 81));
                qv9 qv9Var3 = new qv9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                qv9Var3.setTextSize(gl.M(13.0f));
                qv9Var3.setText(gl.j0(4194304000L, true, false));
                frameLayout.addView(qv9Var3, que.e(-2, -2, 85));
                linearLayout.addView(frameLayout, que.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(f1aVar, que.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.a0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                f1aVar.setReportChanges(true);
                f1aVar.setDelegate(new jm2(this, f1aVar, qv9Var, qv9Var2, qv9Var3));
                f1aVar.setProgress(((float) j) > 7.340032E7f ? b00.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                f1aVar.y.o(false, f1aVar.getProgress());
                nrb.h(pqb.d6, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                ldc ldcVar = new ldc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (fg3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = ce7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = ce7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                ldcVar.a(null, M0);
                nrb.h(pqb.d6, saveToGallerySettingsActivity.getResourceProvider(), ldcVar);
                view2 = ldcVar;
                view3 = view2;
                break;
            case 10:
                view2 = new efa(viewGroup.getContext(), (ck9) null);
                view3 = view2;
                break;
        }
        return uv6.h(view3, view3, -1, -2);
    }
}
