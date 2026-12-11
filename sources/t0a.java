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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t0a extends na {
    public final /* synthetic */ SaveToGallerySettingsActivity d;

    public t0a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 1 || i == 2 || i == 4 || i == 6;
    }

    @Override // df9
    public final int b() {
        return this.d.s.size();
    }

    @Override // df9
    public final int d(int i) {
        return ((u0a) this.d.s.get(i)).a;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        String str;
        View view = zf9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((u0a) arrayList.get(i)).a == 1) {
            ((btb) view).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
            return;
        }
        if (((u0a) arrayList.get(i)).a == 6) {
            ftb ftbVar = (ftb) view;
            x0a d0 = saveToGallerySettingsActivity.d0();
            if (i == saveToGallerySettingsActivity.e) {
                ftbVar.f(jh6.M0(2131745576, null), d0.a, true);
                int i2 = jwb.ak;
                ftbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), R.drawable.msg_filled_data_photos);
                saveToGallerySettingsActivity.c0(ftbVar, i2);
                return;
            }
            ftbVar.f(jh6.M0(2131745569, null), d0.b, false);
            int i3 = jwb.Xj;
            ftbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), R.drawable.msg_filled_data_videos);
            saveToGallerySettingsActivity.c0(ftbVar, i3);
            return;
        }
        if (((u0a) arrayList.get(i)).a == 7) {
            rtb rtbVar = (rtb) view;
            if (i != saveToGallerySettingsActivity.h) {
                rtbVar.setText(((u0a) arrayList.get(i)).d);
                return;
            }
            long j = saveToGallerySettingsActivity.d0().c;
            if (saveToGallerySettingsActivity.c != null) {
                rtbVar.setText(jh6.a0("SaveToGalleryVideoHintCurrent", null, 2131745572, new Object[0]));
                return;
            }
            int i4 = saveToGallerySettingsActivity.a;
            if (i4 == 1) {
                rtbVar.setText(jh6.a0("SaveToGalleryVideoHintUser", null, 2131745570, new Object[0]));
                return;
            } else if (i4 == 4) {
                rtbVar.setText(jh6.a0("SaveToGalleryVideoHintChannels", null, 2131745573, new Object[0]));
                return;
            } else {
                if (i4 == 2) {
                    rtbVar.setText(jh6.a0("SaveToGalleryVideoHintGroup", null, 2131745571, new Object[0]));
                    return;
                }
                return;
            }
        }
        if (((u0a) arrayList.get(i)).a == 5) {
            ((yk5) view).setText(((u0a) arrayList.get(i)).d);
            return;
        }
        if (((u0a) arrayList.get(i)).a == 2) {
            ajc ajcVar = (ajc) view;
            w0a w0aVar = ((u0a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(w0aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                str = user.self ? jh6.M0(2131745557, null) : px2.m(0, user.first_name, user.last_name);
            } else {
                str = b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : null;
            }
            ajcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (w0aVar.a()) {
                if (w0aVar.a) {
                    sb.append(jh6.M0(2131745576, null));
                }
                if (w0aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = w0aVar.c;
                    if (j2 <= 0 || j2 >= 4194304000L) {
                        sb.append(jh6.a0("SaveToGalleryVideos", null, 2131745569, new Object[0]));
                    } else {
                        sb.append(jh6.a0("SaveToGalleryVideosUpTo", null, 2131745568, am.j0(j2, true, false)));
                    }
                }
            } else {
                sb.append(jh6.M0(2131745577, null));
            }
            ajcVar.d(b2, str, sb, i == arrayList.size() - 1 || ((u0a) arrayList.get(i + 1)).a == 2);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        TLObject M0;
        int i3;
        View view2;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view3 = null;
        switch (i) {
            case 1:
                btb btbVar = new btb(viewGroup.getContext());
                btbVar.o(R.drawable.msg_contact_add, jh6.M0(2131747581, null), true);
                btbVar.g(jwb.v6, jwb.u6);
                hxb.h(jwb.d6, null, btbVar);
                view3 = btbVar;
                break;
            case 2:
                View ajcVar = new ajc(4, 0, null, viewGroup.getContext(), false, false);
                hxb.h(jwb.d6, null, ajcVar);
                view = ajcVar;
                view3 = view;
                break;
            case 3:
                view2 = new mka(viewGroup.getContext(), (gp9) null);
                view3 = view2;
                break;
            case 4:
                btb btbVar2 = new btb(viewGroup.getContext());
                btbVar2.k(jh6.M0(2131747573, null), false);
                btbVar2.g(-1, jwb.p7);
                hxb.h(jwb.d6, null, btbVar2);
                view2 = btbVar2;
                view3 = view2;
                break;
            case 5:
                View yk5Var = new yk5(viewGroup.getContext());
                hxb.h(jwb.d6, null, yk5Var);
                view2 = yk5Var;
                view3 = view2;
                break;
            case 6:
                View ftbVar = new ftb(viewGroup.getContext());
                hxb.h(jwb.d6, null, ftbVar);
                view2 = ftbVar;
                view3 = view2;
                break;
            case 7:
                view3 = new rtb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                l6a l6aVar = new l6a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                v0a v0aVar = new v0a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                v0aVar.setTextSize(am.M(13.0f));
                v0aVar.setText(am.j0(524288L, true, false));
                frameLayout.addView(v0aVar, b1f.e(-2, -2, 83));
                v0a v0aVar2 = new v0a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                v0aVar2.setTextSize(am.M(13.0f));
                frameLayout.addView(v0aVar2, b1f.e(-2, -2, 81));
                v0a v0aVar3 = new v0a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                v0aVar3.setTextSize(am.M(13.0f));
                v0aVar3.setText(am.j0(4194304000L, true, false));
                frameLayout.addView(v0aVar3, b1f.e(-2, -2, 85));
                linearLayout.addView(frameLayout, b1f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(l6aVar, b1f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.d0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                l6aVar.setReportChanges(true);
                l6aVar.setDelegate(new ao2(this, l6aVar, v0aVar, v0aVar2, v0aVar3));
                l6aVar.setProgress(((float) j) > 7.340032E7f ? j10.B(j - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j - 524288) / 1.0433331E8f) * 0.7f);
                l6aVar.y.m(false, l6aVar.getProgress());
                hxb.h(jwb.d6, null, linearLayout);
                view = linearLayout;
                view3 = view;
                break;
            case 9:
                zic zicVar = new zic(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (fi3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = li7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = li7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                zicVar.a(null, M0);
                hxb.h(jwb.d6, saveToGallerySettingsActivity.getResourceProvider(), zicVar);
                view2 = zicVar;
                view3 = view2;
                break;
            case 10:
                view2 = new mka(viewGroup.getContext(), (gp9) null);
                view3 = view2;
                break;
        }
        return xz6.h(view3, view3, -1, -2);
    }
}
