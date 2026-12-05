// default package

import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class b8f {
    public static vmb a(vmb vmbVar) {
        return !(vmbVar instanceof xmb) ? vmbVar instanceof wmb ? vmbVar : vmbVar instanceof Serializable ? new wmb(vmbVar) : new xmb(vmbVar) : vmbVar;
    }
}
