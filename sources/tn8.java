// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tn8 {
    public final hgc a;
    public final i3c b;
    public final long c;
    public final String d;
    public final ArrayList e;

    /* JADX WARN: Multi-variable type inference failed */
    public tn8(sm8 sm8Var, hgc hgcVar, long j, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.c = j;
        this.d = str;
        this.e = arrayList;
        i3c i3cVar = new i3c();
        hpc hpcVar = new hpc();
        i3cVar.poll = hpcVar;
        soc socVar = hgcVar.poll;
        hpcVar.id = socVar.id;
        hpcVar.flags = socVar.flags;
        hpcVar.closed = socVar.closed;
        hpcVar.public_voters = socVar.public_voters;
        hpcVar.multiple_choice = socVar.multiple_choice;
        hpcVar.open_answers = socVar.open_answers;
        hpcVar.revoting_disabled = socVar.revoting_disabled;
        hpcVar.shuffle_answers = socVar.shuffle_answers;
        hpcVar.subscribers_only = socVar.subscribers_only;
        hpcVar.countries_iso2 = socVar.countries_iso2;
        hpcVar.hide_results_until_close = socVar.hide_results_until_close;
        hpcVar.creator = socVar.creator;
        hpcVar.quiz = socVar.quiz;
        hpcVar.answers = new ArrayList<>(hgcVar.poll.answers);
        ArrayList<toc> arrayList3 = hgcVar.poll.answers;
        int size = arrayList3.size();
        Object[] objArr = 0;
        int i = 0;
        while (i < size) {
            toc tocVar = arrayList3.get(i);
            i++;
            new woc().text = tocVar.text;
        }
        soc socVar2 = i3cVar.poll;
        soc socVar3 = hgcVar.poll;
        socVar2.question = socVar3.question;
        socVar2.close_period = socVar3.close_period;
        socVar2.close_date = socVar3.close_date;
        socVar2.hash = socVar3.hash;
        apc apcVar = hgcVar.results;
        if (apcVar != null && !TextUtils.isEmpty(apcVar.solution)) {
            apc apcVar2 = hgcVar.results;
            i3cVar.solution = apcVar2.solution;
            i3cVar.solution_entities = apcVar2.solution_entities;
            i3cVar.flags |= 2;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            i3cVar.correct_answers = new ArrayList<>(arrayList2);
            i3cVar.flags |= 1;
        }
        if (sm8Var != null) {
            SparseArray sparseArray = sm8Var.a;
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int keyAt = sparseArray.keyAt(i2);
                jm8 jm8Var = (jm8) sparseArray.valueAt(i2);
                if (jm8Var instanceof om8) {
                    p3c p3cVar = new p3c();
                    p3cVar.url = ((om8) jm8Var).b;
                    p3cVar.optional = true;
                    sm8.k(i3cVar, keyAt, p3cVar);
                } else if (jm8Var instanceof qm8) {
                    sm8.k(i3cVar, keyAt, d0f.h(((qm8) jm8Var).b));
                } else if (jm8Var instanceof tm8) {
                    y2c y2cVar = new y2c();
                    d1c d1cVar = new d1c(objArr == true ? 1 : 0);
                    TLRPC.Document document = ((tm8) jm8Var).b;
                    d1cVar.id = document.id;
                    d1cVar.access_hash = document.access_hash;
                    d1cVar.file_reference = document.file_reference;
                    y2cVar.id = d1cVar;
                    sm8.k(i3cVar, keyAt, y2cVar);
                }
            }
            int size3 = sparseArray.size();
            for (int i3 = 0; i3 < size3; i3++) {
                int keyAt2 = sparseArray.keyAt(i3);
                jm8 jm8Var2 = (jm8) sparseArray.valueAt(i3);
                if (jm8Var2 instanceof om8) {
                    ogc ogcVar = new ogc();
                    edd eddVar = new edd();
                    ogcVar.webpage = eddVar;
                    String str2 = ((om8) jm8Var2).b;
                    eddVar.display_url = str2;
                    eddVar.url = str2;
                    sm8.l(hgcVar, keyAt2, ogcVar);
                } else if (jm8Var2 instanceof qm8) {
                    sm8.l(hgcVar, keyAt2, ((qm8) jm8Var2).b);
                } else if (jm8Var2 instanceof tm8) {
                    rfc rfcVar = new rfc();
                    rfcVar.document = ((tm8) jm8Var2).b;
                    sm8.l(hgcVar, keyAt2, rfcVar);
                }
            }
        }
        this.a = hgcVar;
        this.b = i3cVar;
    }
}
