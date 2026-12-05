// default package

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public interface j16 extends i16 {
    Object call(Object... objArr);

    Object callBy(Map map);

    List getParameters();

    o16 getReturnType();

    List getTypeParameters();

    p16 getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();
}
