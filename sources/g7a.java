// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g7a implements TextWatcher {
    public final d1a a = new d1a(this, 13);
    public final /* synthetic */ n7a b;

    public g7a(n7a n7aVar) {
        this.b = n7aVar;
    }

    public final void a() {
        boolean z;
        boolean z2;
        TLRPC.TL_channelParticipantsSearch tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
        n7a n7aVar = this.b;
        String obj = n7aVar.T1.getText().toString();
        tL_channelParticipantsSearch.q = obj;
        m7a m7aVar = n7aVar.X1;
        TLRPC.ChannelParticipantsFilter channelParticipantsFilter = m7aVar.c;
        if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsSearch) {
            z = !TextUtils.equals(channelParticipantsFilter.q, obj);
            z2 = false;
        } else {
            z = true;
            z2 = true;
        }
        m7aVar.c = tL_channelParticipantsSearch;
        if (z) {
            if (z2) {
                m7aVar.r = false;
                if (m7aVar.n >= 0) {
                    ConnectionsManager.getInstance(m7aVar.a).cancelRequest(m7aVar.n, true);
                    m7aVar.n = -1;
                }
                m7aVar.f = false;
                m7aVar.d.clear();
                m7aVar.h = false;
            } else {
                m7aVar.r = true;
                m7aVar.h = false;
            }
            m7aVar.b();
        }
        lfc lfcVar = n7aVar.Z1;
        if (lfcVar != null) {
            lfcVar.O(true);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int length = editable.length();
        d1a d1aVar = this.a;
        if (length <= 0) {
            pl.r(d1aVar);
            a();
        } else {
            pl.r(d1aVar);
            pl.f3(d1aVar, 300L);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
