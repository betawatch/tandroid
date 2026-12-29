// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class os8 {
    public final TLRPC.TL_messageMediaPoll a;
    public final TLRPC.TL_inputMediaPoll b;
    public final long c;
    public final String d;
    public final ArrayList e;

    /* JADX WARN: Multi-variable type inference failed */
    public os8(mr8 mr8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, long j, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.c = j;
        this.d = str;
        this.e = arrayList;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        nmc nmcVar = new nmc();
        tL_inputMediaPoll.poll = nmcVar;
        gmc gmcVar = tL_messageMediaPoll.poll;
        nmcVar.id = gmcVar.id;
        nmcVar.flags = gmcVar.flags;
        nmcVar.closed = gmcVar.closed;
        nmcVar.public_voters = gmcVar.public_voters;
        nmcVar.multiple_choice = gmcVar.multiple_choice;
        nmcVar.open_answers = gmcVar.open_answers;
        nmcVar.revoting_disabled = gmcVar.revoting_disabled;
        nmcVar.shuffle_answers = gmcVar.shuffle_answers;
        nmcVar.subscribers_only = gmcVar.subscribers_only;
        nmcVar.countries_iso2 = gmcVar.countries_iso2;
        nmcVar.hide_results_until_close = gmcVar.hide_results_until_close;
        nmcVar.creator = gmcVar.creator;
        nmcVar.quiz = gmcVar.quiz;
        nmcVar.answers = new ArrayList<>(tL_messageMediaPoll.poll.answers);
        ArrayList<TLRPC.PollAnswer> arrayList3 = tL_messageMediaPoll.poll.answers;
        int size = arrayList3.size();
        Object[] objArr = 0;
        int i = 0;
        while (i < size) {
            TLRPC.PollAnswer pollAnswer = arrayList3.get(i);
            i++;
            new TLRPC.TL_inputPollAnswer().text = pollAnswer.text;
        }
        gmc gmcVar2 = tL_inputMediaPoll.poll;
        gmc gmcVar3 = tL_messageMediaPoll.poll;
        gmcVar2.question = gmcVar3.question;
        gmcVar2.close_period = gmcVar3.close_period;
        gmcVar2.close_date = gmcVar3.close_date;
        gmcVar2.hash = gmcVar3.hash;
        jmc jmcVar = tL_messageMediaPoll.results;
        if (jmcVar != null && !TextUtils.isEmpty(jmcVar.solution)) {
            jmc jmcVar2 = tL_messageMediaPoll.results;
            tL_inputMediaPoll.solution = jmcVar2.solution;
            tL_inputMediaPoll.solution_entities = jmcVar2.solution_entities;
            tL_inputMediaPoll.flags |= 2;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            tL_inputMediaPoll.correct_answers = new ArrayList<>(arrayList2);
            tL_inputMediaPoll.flags |= 1;
        }
        if (mr8Var != null) {
            SparseArray sparseArray = mr8Var.a;
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int keyAt = sparseArray.keyAt(i2);
                dr8 dr8Var = (dr8) sparseArray.valueAt(i2);
                if (dr8Var instanceof ir8) {
                    TLRPC.TL_inputMediaWebPage tL_inputMediaWebPage = new TLRPC.TL_inputMediaWebPage();
                    tL_inputMediaWebPage.url = ((ir8) dr8Var).b;
                    tL_inputMediaWebPage.optional = true;
                    mr8.k(tL_inputMediaPoll, keyAt, tL_inputMediaWebPage);
                } else if (dr8Var instanceof kr8) {
                    mr8.k(tL_inputMediaPoll, keyAt, hre.h(((kr8) dr8Var).b));
                } else if (dr8Var instanceof nr8) {
                    TLRPC.TL_inputMediaDocument tL_inputMediaDocument = new TLRPC.TL_inputMediaDocument();
                    z5c z5cVar = new z5c(objArr == true ? 1 : 0);
                    TLRPC.Document document = ((nr8) dr8Var).b;
                    z5cVar.id = document.id;
                    z5cVar.access_hash = document.access_hash;
                    z5cVar.file_reference = document.file_reference;
                    tL_inputMediaDocument.id = z5cVar;
                    mr8.k(tL_inputMediaPoll, keyAt, tL_inputMediaDocument);
                }
            }
            int size3 = sparseArray.size();
            for (int i3 = 0; i3 < size3; i3++) {
                int keyAt2 = sparseArray.keyAt(i3);
                dr8 dr8Var2 = (dr8) sparseArray.valueAt(i3);
                if (dr8Var2 instanceof ir8) {
                    TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                    e5d e5dVar = new e5d();
                    tL_messageMediaWebPage.webpage = e5dVar;
                    String str2 = ((ir8) dr8Var2).b;
                    e5dVar.display_url = str2;
                    e5dVar.url = str2;
                    mr8.l(tL_messageMediaPoll, keyAt2, tL_messageMediaWebPage);
                } else if (dr8Var2 instanceof kr8) {
                    mr8.l(tL_messageMediaPoll, keyAt2, ((kr8) dr8Var2).b);
                } else if (dr8Var2 instanceof nr8) {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                    tL_messageMediaDocument.document = ((nr8) dr8Var2).b;
                    mr8.l(tL_messageMediaPoll, keyAt2, tL_messageMediaDocument);
                }
            }
        }
        this.a = tL_messageMediaPoll;
        this.b = tL_inputMediaPoll;
    }
}
