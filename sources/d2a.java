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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d2a extends oa {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public d2a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // jg9
    public final int b() {
        return this.d.s.size();
    }

    @Override // jg9
    public final int d(int i) {
        return ((e2a) this.d.s.get(i)).a;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        String str;
        View view = fh9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((e2a) arrayList.get(i)).a == 1) {
            ((yub) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((e2a) arrayList.get(i)).a == 6) {
            cvb cvbVar = (cvb) view;
            h2a d0 = saveToGallerySettingsActivity.d0();
            if (i == saveToGallerySettingsActivity.e) {
                cvbVar.f(ii6.M0(2131745560, null), d0.a, true);
                int i2 = eyb.Uj;
                cvbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.c0(cvbVar, i2);
                return;
            }
            cvbVar.f(ii6.M0(2131745553, null), d0.b, false);
            int i3 = eyb.Rj;
            cvbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.c0(cvbVar, i3);
            return;
        }
        if (((e2a) arrayList.get(i)).a == 7) {
            ovb ovbVar = (ovb) view;
            if (i != saveToGallerySettingsActivity.h) {
                ovbVar.setText(((e2a) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.d0().c;
            if (saveToGallerySettingsActivity.c != null) {
                ovbVar.setText(ii6.a0("SaveToGalleryVideoHintCurrent", null, 2131745556, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                ovbVar.setText(ii6.a0("SaveToGalleryVideoHintUser", null, 2131745554, new Object[0]));
                return;
            } else if (i4 == 4) {
                ovbVar.setText(ii6.a0("SaveToGalleryVideoHintChannels", null, 2131745557, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    ovbVar.setText(ii6.a0("SaveToGalleryVideoHintGroup", null, 2131745555, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((e2a) arrayList.get(i)).a == 5) {
            ((wl5) view).setText(((e2a) arrayList.get(i)).d);
            return;
        }
        if (((e2a) arrayList.get(i)).a == 2) {
            clc clcVar = (clc) view;
            g2a g2aVar = ((e2a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(g2aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? ii6.M0(2131745541, null) : by2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            clcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (g2aVar.a()) {
                if (g2aVar.a) {
                    sb.append(ii6.M0(2131745560, null));
                }
                if (g2aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = g2aVar.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(ii6.a0("SaveToGalleryVideos", null, 2131745553, new Object[0]));
                    } else {
                        sb.append(ii6.a0("SaveToGalleryVideosUpTo", null, 2131745552, bm.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(ii6.M0(2131745561, null));
            }
            clcVar.d(b2, str, sb, i == arrayList.size() - 1 || ((e2a) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                yub yubVar = new yub(viewGroup.getContext());
                yubVar.o(R.drawable.msg_contact_add, ii6.M0(2131747565, null), true);
                yubVar.g(eyb.p6, eyb.o6);
                gzb.h(eyb.X5, null, yubVar);
                view3 = yubVar;
                break;
            case 2:
                View clcVar = new clc(4, 0, null, viewGroup.getContext(), false, false);
                gzb.h(eyb.X5, null, clcVar);
                view = clcVar;
                view3 = view;
                break;
            case 3:
                view2 = new ama(viewGroup.getContext(), (qs9) null);
                view3 = view2;
                break;
            case 4:
                yub yubVar2 = new yub(viewGroup.getContext());
                yubVar2.k(ii6.M0(2131747557, null), false);
                yubVar2.g(-1, eyb.j7);
                gzb.h(eyb.X5, null, yubVar2);
                view2 = yubVar2;
                view3 = view2;
                break;
            case 5:
                View wl5Var = new wl5(viewGroup.getContext());
                gzb.h(eyb.X5, null, wl5Var);
                view2 = wl5Var;
                view3 = view2;
                break;
            case 6:
                View cvbVar = new cvb(viewGroup.getContext());
                gzb.h(eyb.X5, null, cvbVar);
                view2 = cvbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new ovb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                t7a t7aVar = new t7a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                f2a f2aVar = new f2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                f2aVar.setTextSize(bm.M(13.0f));
                f2aVar.setText(bm.j0(524288L, true, false));
                frameLayout.addView(f2aVar, j3f.e(-2, -2, 83));
                f2a f2aVar2 = new f2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                f2aVar2.setTextSize(bm.M(13.0f));
                frameLayout.addView(f2aVar2, j3f.e(-2, -2, 81));
                f2a f2aVar3 = new f2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                f2aVar3.setTextSize(bm.M(13.0f));
                f2aVar3.setText(bm.j0(4194304000L, true, false));
                frameLayout.addView(f2aVar3, j3f.e(-2, -2, 85));
                linearLayout.addView(frameLayout, j3f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(t7aVar, j3f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.d0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                t7aVar.setReportChanges(true);
                t7aVar.setDelegate(new mo2(this, t7aVar, f2aVar, f2aVar2, f2aVar3));
                t7aVar.setProgress(((float) j) > 7.340032E7f ? o40.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                t7aVar.y.k(false, t7aVar.getProgress());
                gzb.h(eyb.X5, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                blc blcVar = new blc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (si3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = mj7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = mj7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                blcVar.a(null, M0);
                gzb.h(eyb.X5, saveToGallerySettingsActivity.getResourceProvider(), blcVar);
                view2 = blcVar;
                view3 = view2;
                break;
            case 10:
                view2 = new ama(viewGroup.getContext(), (qs9) null);
                view3 = view2;
                break;
        }
        return e37.h(view3, view3, -1, -2);
    }
}
